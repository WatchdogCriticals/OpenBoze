/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.PlayerFaceExtractor
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.player.PlayerSkin
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.OpacityDownMode;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.access.ClientAccessor18;
import dev.boze.client.utils.state.DoubleState5;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Radar
extends Scale
implements ClientAccessor18 {
    public static final Radar K;
    private final ValueSetting2 L;
    private final ToggleOption M;
    private final SliderOption N;
    private final ToggleOption O;
    private final SliderOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final ToggleOption U;
    private final OptionBaseSubclass7 V;
    private final ClientColorBindingImpl W;
    private final ClientColorBindingImpl X;
    private final ClientColorBindingImpl Y;
    private final ClientColorBindingImpl Z;
    private final ModeOption aa;
    private final SliderOption ab;
    private final SliderOption ac;
    private final ToggleOption ad;
    private final ClientColorBindingImpl ae;
    private final ToggleOption af;
    private final ClientColorBindingImpl ag;
    private final SliderOption ah;
    private final ArrayList ai;
    private final LinkedList aj;
    private static final long cb;
    private static final Map mb;

    public Radar() {
        long l = cb ^ 0x357BF7D59FFL;
        long l2 = l ^ 0x5F4382349B83L;
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        super((short)n, n2, n3, "Radar", "Minimap radar showing nearby entities", 80.0, 80.0);
        this.L = new ValueSetting2("Radius", 160, 16, 256, 1, "Radar range in blocks");
        this.M = new ToggleOption("Rotate", true, "Rotate radar with player yaw");
        this.N = new SliderOption("DotSize", 1.5, 0.5, 4.0, 0.5, "Size of entity dots");
        this.O = new ToggleOption("Heads", true, "Show player heads instead of dots");
        this.P = new SliderOption("HeadSize", 4.0, 2.0, 10.0, 0.5, "Size of player heads", this.O::a);
        this.Q = new ToggleOption("Custom", false, "Manually pick which entities to show by type instead of the group toggles\n'.set radar entities add <entity>' - Add an entity\n'.set radar entities del <entity>' - Remove an entity\n'.set radar entities list' - List entities\n'.set radar entities clear' - Clear entities\n");
        this.R = new ToggleOption("Players", true, "Show players", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x5EFA43A065A0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5988363413889272096L, (long)l);
                    
                    bl = this.Q.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.S = new ToggleOption("Friends", true, "Show friends", () -> {
            boolean bl;
            long l = cb ^ 0x16BD7D8F5F03L;
            long l2 = l ^ 0x779E540D08C5L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7618323152501732285L, (long)l);
            
            bl = this.Q.a();
            if (callSite == null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7715851439082480604L, (long)l) == false) return false;
            }
            return true;
        });
        this.T = new ToggleOption("Monsters", false, "Show monsters", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x8EBE6450C62L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4240322520293941470L, (long)l);
                    
                    bl = this.Q.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.U = new ToggleOption("Animals", false, "Show animals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x3BC4B8BD0A00L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4375974858548160192L, (long)l);
                    
                    bl = this.Q.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.V = new OptionBaseSubclass7("Entities", "Entities to show on radar").a(new Object[]{Radar::a});
        this.W = ZkmStringPool.a("r", (Object)new Object[]{new ClientColorBindingImpl("Player", ISO88591CryptoHelper3.r, "Player dot color", this.R::a)}, (long)-8021601938748226115L, (long)l);
        this.X = ZkmStringPool.a("r", (Object)new Object[]{new ClientColorBindingImpl("Friend", ISO88591CryptoHelper3.s, "Friend dot color", this.S::a)}, (long)-8021601938748226115L, (long)l);
        this.Y = ZkmStringPool.a("r", (Object)new Object[]{new ClientColorBindingImpl("Monster", ISO88591CryptoHelper3.t, "Monster dot color", this.T::a)}, (long)-8021601938748226115L, (long)l);
        this.Z = ZkmStringPool.a("r", (Object)new Object[]{new ClientColorBindingImpl("Animal", ISO88591CryptoHelper3.u, "Animal dot color", this.U::a)}, (long)-8021601938748226115L, (long)l);
        this.aa = new ModeOption("MapHeight", OpacityDownMode.Off, "Map Y-difference to dot visuals\n - Off: flat color\n - Opacity: fades opacity with Y distance\n - Down: brighter above, darker below\n - Up: darker above, brighter below\nNote: Up/Down only applies to changing colors, and non-head dots\n");
        this.ab = new SliderOption("MaxDist", 16.0, 4.0, 64.0, 1.0, "Y distance at which opacity reaches minimum", () -> {
            boolean bl;
            long l = cb ^ 0x52CAFA585FABL;
            
            bl = this.aa.a() == OpacityDownMode.Opacity;
        
            return bl;
        });
        this.ac = new SliderOption("MinOpacity", 0.1, 0.0, 1.0, 0.05, "Minimum opacity at max Y distance", () -> {
            boolean bl;
            long l = cb ^ 0x63F98B358399L;
            
            bl = this.aa.a() == OpacityDownMode.Opacity;
        
            return bl;
        });
        this.ad = new ToggleOption("Background", true, "Draw own background when HUD background is off", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x4BA5A6AEE872L;
                    CallSite callSite = ZkmStringPool.a("r", (long)2393410778333035314L, (long)l);
                    
                    bl = HUD.x.aa.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.ae = ZkmStringPool.a("r", (Object)new Object[]{new ClientColorBindingImpl("BgColor", ISO88591CryptoHelper3.P, "Radar background color", () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block7: {
                l = cb ^ 0x6BE41A6D3241L;
                callSite = ZkmStringPool.a("r", (long)-359098102367231743L, (long)l);
                
                bl = this.ad.a();
                if (callSite == null) break block7;
            
                {
                    if (!bl) return false;
                }
                bl = HUD.x.aa.a();
            }
            
            if (callSite == null) return bl;
            if (bl) return false;
            return true;
        
        })}, (long)-8021601938748226115L, (long)l);
        this.af = new ToggleOption("CenterDot", false, "Show player marker at center");
        this.ag = ZkmStringPool.a("r", (Object)new Object[]{new ClientColorBindingImpl("CenterColor", ISO88591CryptoHelper3.a, "Center dot color", this.af::a)}, (long)-8021601938748226115L, (long)l);
        this.ah = new SliderOption("CenterSize", 1.5, 0.5, 4.0, 0.5, "Size of center dot", this.af::a);
        this.ai = new ArrayList();
        this.aj = new LinkedList();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        Minecraft minecraft;
        long l = cb ^ 0x66A27CAF3BA7L;
        long l2 = l ^ 0xD48B736A6CBL;
        CallSite callSite = ZkmStringPool.a("r", (long)-945132035500906265L, (long)l);
        
        if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
            return;
        }
    
        
        minecraft = Radar.l;
    
        {
            if (minecraft.level == null) return;
        }
        
        
        if (Radar.l.player == null) {
            return;
        }
    
    
        this.ai.clear();
        Iterator iterator = Radar.l.level.entitiesForRendering().iterator();
        while (iterator.hasNext()) {
            Entity entity = (Entity)iterator.next();
            
            if (!(entity instanceof LivingEntity)) continue;
        
            LivingEntity livingEntity = (LivingEntity)entity;
            
            if (entity == Radar.l.player) {
                continue;
            }
        
            
            if (livingEntity.isDeadOrDying()) {
                continue;
            }
        
            
            if (Radar.l.player.distanceTo(entity) > (float)this.L.a(new Object[0]).intValue()) {
                continue;
            }
        
            Object[] objectArray = new Object[2];
            objectArray[1] = entity;
            objectArray[0] = l2;
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-917235302562495063L, (long)l) == false) {
                continue;
            }
        
            this.ai.add(livingEntity);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        block96: {
            block97: {
                block94: {
                    block95: {
                        block93: {
                            block92: {
                                block89: {
                                    block90: {
                                        block91: {
                                            block88: {
                                                var2_2 = (Long)var1_1[0];
                                                var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                                v0 = var2_2;
                                                var5_4 = v0 ^ 26411641879116L;
                                                var7_5 = v0 ^ 91697474739804L;
                                                var9_6 = v0 ^ 36361479949836L;
                                                var11_7 = v0 ^ 121898716547764L;
                                                var13_8 = v0 ^ 53876145232865L;
                                                var15_9 = v0 ^ 22747422839635L;
                                                var17_10 = v0 ^ 9954981352323L;
                                                var19_11 = v0 ^ 132442953066358L;
                                                var21_12 = v0 ^ 74585718030186L;
                                                var23_13 = v0 ^ 17150374821820L;
                                                var25_14 = v0 ^ 15388420617891L;
                                                var28_15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8942451388785295948L, (long)var2_2);
                                                var27_16 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
                                                var30_17 = 80.0 * var28_15;
                                                v1 = new Object[1];
                                                v1[0] = var30_17;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-9086459215521021660L, (long)var2_2);
                                                v2 = new Object[1];
                                                v2[0] = var30_17;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-8998889138698315926L, (long)var2_2);
                                                v3 = new Object[1];
                                                v3[0] = var15_9;
                                                var32_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-9129062782000685416L, (long)var2_2);
                                                v4 = new Object[1];
                                                v4[0] = var13_8;
                                                var34_19 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-9061550572622596681L, (long)var2_2);
                                                
                                                v5 = this.y.a();
                                                if (var27_16 == null) break block88;
                                            
                                                {
                                                    if (!v5) ** GOTO lbl96
                                                    v5 = HUD.x.aa.a();
                                                    v11 = var27_16;
                                                    if (var2_2 <= 0L) ** GOTO lbl103
                                                }
                                                if (v11 == null || var2_2 <= 0L) break block88;
                                                if (!v5) ** GOTO lbl96
                                                if (var2_2 < 0L) break block90;
                                                if (HUD.x.ac.a().booleanValue()) {
                                                    v12 = new Object[1];
                                                    v12[0] = var5_4;
                                                    v13 = new Object[7];
                                                    v13[6] = var23_13;
                                                    v13[5] = Float.valueOf(1.0f);
                                                    v13[4] = ISO88591CryptoHelper3.a.b.a(v12);
                                                    v13[3] = var30_17;
                                                    v13[2] = var30_17;
                                                    v13[1] = (double)var34_19;
                                                    v13[0] = (double)var32_18;
                                                    ClientComponent73.a.r(v13);
                                                }
                                                
                                                v14 = var32_18;
                                                if (var2_2 < 0L) break block89;
                                                v15 = new Object[6];
                                                v15[5] = HUD.x.ab.a(new Object[0]);
                                                v15[4] = var30_17;
                                                v15[3] = var30_17;
                                                v15[2] = (double)var34_19;
                                                v15[1] = var7_5;
                                                v15[0] = (double)v14;
                                                FloatState5.g(v15);
                                                break block90;
lbl96:
                                                // 2 sources

                                                v5 = this.ad.a();
                                            
                                            }
                                            
                                            v11 = var27_16;
lbl103:
                                            // 2 sources

                                            if (v11 == null) break block91;
                                        
                                            {
                                                if (!v5) break block90;
                                            }
                                            v5 = HUD.x.aa.a();
                                        }
                                        if (!v5) {
                                            var36_20 = this.ae.a(new Object[0]);
                                            v19 = new Object[7];
                                            v19[6] = Float.valueOf(var36_20.c);
                                            v19[5] = var36_20.b;
                                            v19[4] = var30_17;
                                            v19[3] = var17_10;
                                            v19[2] = var30_17;
                                            v19[1] = (double)var34_19;
                                            v19[0] = (double)var32_18;
                                            FloatState5.j(v19);
                                        }
                                    }
                                    v14 = var32_18 + var30_17 / 2.0;
                                }
                                var36_21 = v14;
                                var38_22 = var34_19 + var30_17 / 2.0;
                                var40_23 = var30_17 / 2.0;
                                
                                v20 = this;
                                if (var27_16 == null) break block92;
                            
                                {
                                    if (!v20.af.a().booleanValue()) break block93;
                                }
                                v20 = this;
                            }
                            var42_24 = v20.ah.a(new Object[0]) * var28_15;
                            var44_26 = this.ag.a(new Object[0]);
                            v23 = new Object[7];
                            v23[6] = Float.valueOf(var44_26.c);
                            v23[5] = var44_26.b;
                            v23[4] = var42_24;
                            v23[3] = var17_10;
                            v23[2] = var42_24;
                            v23[1] = (double)(var38_22 - var42_24 / 2.0);
                            v23[0] = (double)(var36_21 - var42_24 / 2.0);
                            FloatState5.j(v23);
                        }
                        
                        v24 = Radar.l;
                        if (var27_16 == null) break block94;
                    
                        {
                            if (v24.player != null) break block95;
                            return;
                        }
                    }
                    v24 = Radar.l;
                }
                var42_25 = v24.getDeltaTracker().getGameTimeDeltaPartialTick(true);
                var43_27 = Math.toRadians(Radar.l.player.getViewYRot(var42_25));
                v27 = new Object[2];
                v27[1] = var9_6;
                v27[0] = Radar.l.player;
                var45_28 = EntityHelper11.a(v27);
                var46_29 = var45_28.y;
                var48_30 = var45_28.y;
                for (LivingEntity var51_33 : this.ai) {
                    block98: {
                        v28 = new Object[2];
                        v28[1] = var9_6;
                        v28[0] = var51_33;
                        var52_34 = EntityHelper11.a(v28);
                        var53_35 = var52_34.y;
                        
                        v29 = var53_35;
                        if (var2_2 < 0L) break block96;
                        v30 = var46_29;
                        if (var27_16 == null) break block97;
                    
                        {
                            if (!(v29 < v30)) break block98;
                        }
                        var46_29 = var53_35;
                    }
                    
                    v33 = var53_35 == var48_30 ? 0 : (var53_35 > var48_30 ? 1 : -1);
                
                    if (v33 <= 0) continue;
                    var48_30 = var53_35;
                }
                v29 = var48_30;
                if (var2_2 <= 0L) break block96;
                v30 = var46_29;
            }
            v29 = v29 - v30;
        }
        var50_32 = v29;
        var52_34 = this.ai.iterator();
        block71: while (true) {
            block109: {
                block110: {
                    block111: {
                        block107: {
                            block108: {
                                block104: {
                                    block105: {
                                        v35 = var52_34.hasNext();
                                        do {
                                            block106: {
                                                block102: {
                                                    block103: {
                                                        block101: {
                                                            block99: {
                                                                block100: {
                                                                    if (v35 == false) return;
                                                                    var53_36 = (LivingEntity)var52_34.next();
                                                                    v36 = new Object[2];
                                                                    v36[1] = var9_6;
                                                                    v36[0] = var53_36;
                                                                    var54_49 = EntityHelper11.a(v36);
                                                                    var55_50 = var54_49.x - var45_28.x;
                                                                    var57_51 = var54_49.z - var45_28.z;
                                                                    var59_52 = var40_23 / (double)this.L.a(new Object[0]).intValue();
                                                                    var61_53 = var55_50 * var59_52;
                                                                    var63_54 = var57_51 * var59_52;
                                                                    
                                                                    v37 = this.M.a().booleanValue();
                                                                    v38 = var27_16;
                                                                    if (var2_2 >= 0L) {
                                                                        if (v38 == null) break block99;
                                                                        if (v37 == 0) break block100;
                                                                    }
                                                                    ** GOTO lbl260
                                                                
                                                                    var65_37 = Math.sin(3.141592653589793 - var43_27);
                                                                    var67_41 = Math.cos(3.141592653589793 - var43_27);
                                                                    var69_42 /* !! */  = var61_53 * var67_41 - var63_54 * var65_37;
                                                                    var71_43 /* !! */  = var61_53 * var65_37 + var63_54 * var67_41;
                                                                    var61_53 = var69_42 /* !! */ ;
                                                                    var63_54 = var71_43 /* !! */ ;
                                                                }
                                                                v37 = (cfr_temp_0 = Math.abs(var61_53) - var40_23) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                            }
                                                            
                                                            v38 = var27_16;
lbl260:
                                                            // 2 sources

                                                            if (var2_2 >= 0L) {
                                                                if (v38 == null) break block101;
                                                                if (v37 > 0) continue block71;
                                                            }
                                                            ** GOTO lbl273
                                                        
                                                            cfr_temp_1 = Math.abs(var63_54) - var40_23;
                                                            v37 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                        }
                                                        
                                                        if (var2_2 <= 0L) break block102;
                                                        v38 = var27_16;
lbl273:
                                                        // 2 sources

                                                        if (v38 == null) break block102;
                                                        if (v37 <= 0) break block103;
                                                    
                                                        if (var2_2 >= 0L) continue block71;
                                                    }
                                                    
                                                    v42 = this;
                                                    if (var27_16 == null) break block104;
                                                    v37 = (int)v42.O.a().booleanValue();
                                                
                                                }
                                                
                                                if (v37 == 0) break block105;
                                            
                                                {
                                                    v47 = var53_36;
                                                    if (var27_16 == null) break block106;
                                                    if (!(v47 instanceof Player)) break block105;
                                                }
                                                v47 = var53_36;
                                            }
                                            var65_38 = (Player)v47;
                                            var66_40 = Radar.l.getConnection().getPlayerInfo(var65_38.getUUID());
                                            if (var66_40 == null) break block105;
                                            var67_41 = this.P.a(new Object[0]) * var28_15;
                                            var69_42 /* !! */  = (double)(var36_21 + var61_53 - var67_41 / 2.0);
                                            var71_43 /* !! */  = (double)(var38_22 + var63_54 - var67_41 / 2.0);
                                            v35 = this.aj.add(new DoubleState5(var66_40, var69_42 /* !! */ , var71_43 /* !! */ , (int)(var67_41 + 0.5)));
                                        } while (var2_2 < 0L);
                                        if (var27_16 != null) continue;
                                    }
                                    v42 = this;
                                }
                                var65_39 = v42.N.a(new Object[0]) * var28_15;
                                var67_41 = (double)(var36_21 + var61_53 - var65_39 / 2.0);
                                var69_42 /* !! */  = (double)(var38_22 + var63_54 - var65_39 / 2.0);
                                v48 = new Object[2];
                                v48[1] = var53_36;
                                v48[0] = var11_7;
                                var71_44 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v48, (long)-8958223941559959769L, (long)var2_2);
                                var72_45 = (OpacityDownMode)this.aa.a();
                                var73_46 = var54_49.y - var45_28.y;
                                var75_47 = var71_44.c;
                                
                                v49 = var72_45;
                                v50 = OpacityDownMode.Off;
                                if (var2_2 < 0L || var27_16 == null) break block107;
                            
                                {
                                    if (v49 != v50) break block108;
                                    v54 = new Object[7];
                                    v54[6] = Float.valueOf(var75_47);
                                    v54[5] = var71_44.b;
                                    v54[4] = var65_39;
                                    v54[3] = var17_10;
                                    v54[2] = var65_39;
                                    v54[1] = var69_42 /* !! */ ;
                                    v54[0] = var67_41;
                                    FloatState5.j(v54);
                                    v55 = var27_16;
                                    if (var2_2 < 0L) break block109;
                                    if (v55 != null) break block110;
                                }
                            }
                            v49 = var72_45;
                            v50 = OpacityDownMode.Opacity;
                        }
                        
                        if (v49 == v50) {
                        }
                        ** GOTO lbl396
                    
                        {
                            v59 = new Object[2];
                            v59[1] = var19_11;
                            v59[0] = var73_46;
                            v60 = new Object[7];
                            v60[6] = Float.valueOf(var75_47 * ZkmStringPool.a("\u00fd", (Object)this, (Object)v59, (long)-9192874082727856991L, (long)var2_2));
                            v60[5] = var71_44.b;
                            v60[4] = var65_39;
                            v60[3] = var17_10;
                            v60[2] = var65_39;
                            v60[1] = var69_42 /* !! */ ;
                            v60[0] = var67_41;
                            FloatState5.j(v60);
                            v55 = var27_16;
                            if (var2_2 <= 0L) break block109;
                            if (v55 != null) break block110;
lbl396:
                            // 2 sources

                            if (!(var71_44.b instanceof LYr4ZbCryptoHelper)) break block111;
                        }
                        v61 = new Object[7];
                        v61[6] = Float.valueOf(var75_47);
                        v61[5] = var71_44.b;
                        v61[4] = var65_39;
                        v61[3] = var17_10;
                        v61[2] = var65_39;
                        v61[1] = var69_42 /* !! */ ;
                        v61[0] = var67_41;
                        FloatState5.j(v61);
                        v55 = var27_16;
                        if (var2_2 <= 0L) break block109;
                        if (v55 != null) break block110;
                    }
                    v62 = new Object[5];
                    v62[4] = var50_32;
                    v62[3] = var46_29;
                    v62[2] = var54_49.y;
                    v62[1] = var25_14;
                    v62[0] = var71_44;
                    var76_48 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v62, (long)-8819309019632167368L, (long)var2_2);
                    v63 = new Object[7];
                    v63[6] = Float.valueOf(var75_47);
                    v63[5] = var76_48;
                    v63[4] = var21_12;
                    v63[3] = var65_39;
                    v63[2] = var65_39;
                    v63[1] = var69_42 /* !! */ ;
                    v63[0] = var67_41;
                    FloatState5.i(v63);
                }
                v55 = var27_16;
            }
            if (v55 == null) break;
        }
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        CallSite callSite = ZkmStringPool.a("r", (long)8469037135489789837L, (long)l);
        while (!this.aj.isEmpty()) {
            DoubleState5 doubleState5 = (DoubleState5)this.aj.poll();
            PlayerFaceExtractor.extractRenderState((GuiGraphicsExtractor)guiGraphicsExtractor, (PlayerSkin)doubleState5.a.getSkin(), (int)((int)doubleState5.b), (int)((int)doubleState5.c), (int)doubleState5.d);
            if (callSite != null) continue;
        }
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
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block13: {
            long l4 = l3 = cb ^ 0x7D6CD7FA16F7L;
            l2 = l4 ^ 0x44A3DA41181FL;
            l = l4 ^ 0x32BAB752D728L;
            callSite = ZkmStringPool.a("r", (long)-2327748968111061577L, (long)l3);
            
            entityType2 = entityType;
            if (callSite == null) break block13;
        
            {
                if (entityType2 == EntityTypes.PLAYER) return true;
            }
            entityType2 = entityType;
        }
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityType2;
        bl = EntityHelper15.c(objectArray);
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = entityType;
            if (!EntityHelper15.d(objectArray)) return false;
        }
        return true;
    }

    private boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = cb ^ l) ^ 0x3BCA8BB22B58L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.V.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block76: {
            block77: {
                block72: {
                    block73: {
                        block75: {
                            block74: {
                                block67: {
                                    block68: {
                                        block78: {
                                            block71: {
                                                block69: {
                                                    block70: {
                                                        block65: {
                                                            block66: {
                                                                var2_2 = (Long)var1_1[0];
                                                                var4_3 = (Entity)var1_1[1];
                                                                v0 = var2_2 = Radar.cb ^ var2_2;
                                                                var5_4 = v0 ^ 133880322476379L;
                                                                var7_5 = v0 ^ 123204368577935L;
                                                                var9_6 = v0 ^ 18688139627856L;
                                                                var11_7 = v0 ^ 92808163923365L;
                                                                var13_8 = v0 ^ 53890727404018L;
                                                                var15_9 = ZkmStringPool.a("r", (long)-7428639210285825299L, (long)var2_2);
                                                                
                                                                v1 = var4_3 instanceof RemotePlayerSubclass;
                                                                if (var15_9 == null) break block65;
                                                            
                                                                {
                                                                    if (!v1) break block66;
                                                                    return false;
                                                                }
                                                            }
                                                            v1 = this.Q.a();
                                                        }
                                                        
                                                        v4 = var15_9;
                                                        if (var2_2 >= 0L) {
                                                            if (v4 == null) break block67;
                                                        }
                                                        ** GOTO lbl114
                                                    
                                                        {
                                                            if (!v1) break block68;
                                                            v11 = var4_3 instanceof Player;
                                                            if (var15_9 == null) return v11;
                                                        }
                                                        if (!v11) break block78;
                                                        v12 = new Object[2];
                                                        v12[1] = var4_3;
                                                        v12[0] = var11_7;
                                                        v13 /* !! */  = ZkmStringPool.a("r", (Object)v12, (long)-7319162730576926513L, (long)var2_2);
                                                        v14 = var15_9;
                                                        if (var2_2 <= 0L) ** GOTO lbl70
                                                        if (v14 != null) {
                                                            if (v13 /* !! */  != false) {
                                                                return false;
                                                            }
                                                            v15 = new Object[2];
                                                            v15[1] = var13_8;
                                                            v15[0] = EntityTypes.PLAYER;
                                                            v13 /* !! */  = (CallSite)this.V.i(v15);
                                                        }
                                                        
                                                        v14 = var15_9;
lbl70:
                                                        // 2 sources

                                                        if (var2_2 >= 0L) {
                                                            if (v14 == null) break block69;
                                                        }
                                                        ** GOTO lbl90
                                                    
                                                        {
                                                            if (v13 /* !! */  != false) break block70;
                                                            return false;
                                                        }
                                                    }
                                                    v18 = new Object[2];
                                                    v18[1] = var7_5;
                                                    v18[0] = var4_3;
                                                    v13 /* !! */  = ZkmStringPool.a("r", (Object)v18, (long)-7365100543822303892L, (long)var2_2);
                                                }
                                                
                                                v14 = var15_9;
lbl90:
                                                // 2 sources

                                                if (v14 == null) return (boolean)v13 /* !! */ ;
                                            
                                                {
                                                    if (v13 /* !! */  == false) break block71;
                                                    return this.S.a();
                                                }
                                            }
                                            v13 /* !! */  = (CallSite)true;
                                            return (boolean)v13 /* !! */ ;
                                        }
                                        v21 = new Object[2];
                                        v21[1] = var13_8;
                                        v21[0] = var4_3.getType();
                                        v11 = this.V.i(v21);
                                        return v11;
                                    }
                                    v1 = var4_3 instanceof Player;
                                }
                                
                                v4 = var15_9;
lbl114:
                                // 2 sources

                                if (var2_2 >= 0L) {
                                    if (v4 == null) break block72;
                                }
                                ** GOTO lbl169
                            
                                {
                                    if (!v1) break block73;
                                    v26 = new Object[2];
                                    v26[1] = var4_3;
                                    v26[0] = var11_7;
                                    v27 /* !! */  = ZkmStringPool.a("r", (Object)v26, (long)-7319162730576926513L, (long)var2_2);
                                    v28 = var15_9;
                                    if (var2_2 < 0L) ** GOTO lbl148
                                    if (v28 == null) break block74;
                                }
                                if (v27 /* !! */  != false) {
                                    return false;
                                }
                                v29 = new Object[2];
                                v29[1] = var7_5;
                                v29[0] = var4_3;
                                v27 /* !! */  = ZkmStringPool.a("r", (Object)v29, (long)-7365100543822303892L, (long)var2_2);
                            }
                            
                            v28 = var15_9;
lbl148:
                            // 2 sources

                            if (v28 == null) return (boolean)v27 /* !! */ ;
                        
                            {
                                if (v27 /* !! */  == false) break block75;
                                return this.S.a();
                            }
                        }
                        v27 /* !! */  = (CallSite)this.R.a();
                        return (boolean)v27 /* !! */ ;
                    }
                    v32 = new Object[2];
                    v32[1] = var5_4;
                    v32[0] = var4_3;
                    v1 = EntityHelper15.b(v32);
                }
                
                v4 = var15_9;
lbl169:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v4 == null) break block76;
                }
                ** GOTO lbl189
            
                {
                    if (!v1) break block77;
                    return this.T.a();
                }
            }
            v35 = new Object[2];
            v35[1] = var9_6;
            v35[0] = var4_3;
            v1 = EntityHelper15.a(v35);
        }
        
        v4 = var15_9;
lbl189:
        // 2 sources

        if (v4 == null) return v1;
    
        {
            if (v1 == false) return false;
            return this.U.a();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private StringState9 a(Object[] objectArray) {
        Object object;
        long l;
        block14: {
            long l2;
            Entity entity;
            block15: {
                CallSite callSite;
                block12: {
                    block13: {
                        l = (Long)objectArray[0];
                        entity = (Entity)objectArray[1];
                        long l3 = l = cb ^ l;
                        l2 = l3 ^ 0x4BF5DFDE5425L;
                        long l4 = l3 ^ 0x423B6E51A8F1L;
                        callSite = ZkmStringPool.a("r", (long)-8820834466450759789L, (long)l);
                        
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l4;
                        objectArray2[0] = entity;
                        object = ZkmStringPool.a("r", (Object)objectArray2, (long)-8883391885895176174L, (long)l);
                        if (callSite == null) break block12;
                    
                        if (object == false) break block13;
                        return this.X.a(new Object[0]);
                    }
                    object = entity instanceof Player;
                }
                
                if (l < 0L || callSite == null) break block14;
            
                if (object == false) break block15;
                return this.W.a(new Object[0]);
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l2;
            objectArray3[0] = entity;
            object = EntityHelper15.b(objectArray3);
        }
        
        if (object == false) return this.Z.a(new Object[0]);
        return this.Y.a(new Object[0]);
    
    }

    /*
     * Unable to fully structure code
     */
    private IntState5 a(Object[] var1_1) {
        block15: {
            block14: {
                block13: {
                    var2_2 = (StringState9)var1_1[0];
                    var3_3 = (Long)var1_1[1];
                    var5_4 = (Double)var1_1[2];
                    var7_5 = (Double)var1_1[3];
                    var9_6 = (Double)var1_1[4];
                    v0 = var3_3 = Radar.cb ^ var3_3;
                    var11_7 = v0 ^ 4568883052590L;
                    var13_8 = v0 ^ 120104935268615L;
                    var15_9 = ZkmStringPool.a("r", (long)8755414299117413252L, (long)var3_3);
                    
                    if (var9_6 < 0.01) {
                    }
                    ** GOTO lbl21
                
                    var16_10 = 0.5f;
                    
                    break block13;
lbl21:
                    // 1 sources

                    v2 = var5_4 - var7_5;
                    v3 = var9_6;
                
                    var16_10 = (float)(v2 / v3);
                }
                if (this.aa.a() == OpacityDownMode.Down) {
                    var16_10 = 1.0f - var16_10;
                }
                var17_11 = var2_2.b;
                
                if (!(var17_11 instanceof ISO88591CryptoHelper2)) break block14;
            
                var18_12 = (ISO88591CryptoHelper2)var17_11;
                v6 = new Object[2];
                v6[1] = var13_8;
                v6[0] = Float.valueOf(var16_10);
                return var18_12.b(v6);
            }
            v7 = new Object[1];
            v7[0] = var11_7;
            var18_13 = var17_11.a(v7);
            
            if (!(var16_10 < 0.5f)) break block15;
        
            var19_14 = 0.4 + (double)var16_10 / 0.5 * 0.6;
            return new IntState5(Mth.clamp((int)((int)((double)var18_13.d * var19_14)), (int)0, (int)255), Mth.clamp((int)((int)((double)var18_13.e * var19_14)), (int)0, (int)255), Mth.clamp((int)((int)((double)var18_13.f * var19_14)), (int)0, (int)255));
        }
        
        cfr_temp_0 = var16_10 - 0.5f;
        v9 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
    
        if (v9 > 0) {
            var19_15 = ((double)var16_10 - 0.5) / 0.5;
            return new IntState5(Mth.clamp((int)((int)((double)var18_13.d + (double)(255 - var18_13.d) * var19_15 * 0.6)), (int)0, (int)255), Mth.clamp((int)((int)((double)var18_13.e + (double)(255 - var18_13.e) * var19_15 * 0.6)), (int)0, (int)255), Mth.clamp((int)((int)((double)var18_13.f + (double)(255 - var18_13.f) * var19_15 * 0.6)), (int)0, (int)255));
        }
        return var18_13;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private float a(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        block5: {
            double d4;
            double d5;
            block6: {
                double d6 = (Double)objectArray[0];
                long l = (Long)objectArray[1];
                l = cb ^ l;
                d5 = Math.abs(d6);
                d4 = this.ab.a(new Object[0]);
                d3 = this.ac.a(new Object[0]);
                CallSite callSite = ZkmStringPool.a("r", (long)-1705721451287973295L, (long)l);
                
                d2 = d5;
                d = d4;
                if (callSite == null) break block5;
            
                if (!(d2 >= d)) break block6;
                return (float)d3;
            }
            d2 = d5;
            d = d4;
        }
        double d7 = d2 / d;
        return (float)(1.0 - d7 * (1.0 - d3));
    }

    private static ClientColorBindingImpl a(Object[] objectArray) {
        ClientColorBindingImpl clientColorBindingImpl = (ClientColorBindingImpl)objectArray[0];
        clientColorBindingImpl.o = true;
        return clientColorBindingImpl;
    }

    private double p(Object[] objectArray) {
        return this.x.a(new Object[0]) * HUD.x.A.a(new Object[0]);
    }

    static {
        cb = 19637990771905L;
        mb = new HashMap(13);
        K = new Radar();
    }

    private static String c(byte[] byArray) {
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

