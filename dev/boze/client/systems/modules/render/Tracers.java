/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FeetBodyMode3;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Tracers
extends Module {
    public static final Tracers x;
    private final ToggleOption y;
    private ModeOption z;
    private final Value0Setting A;
    private final ValueSetting9 B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final OptionBaseSubclass7 J;
    private final ClientColorBindingImpl K;
    private final ClientColorBindingImpl L;
    private final ClientColorBindingImpl M;
    private final ClientColorBindingImpl N;
    private final ClientColorBindingImpl O;
    private final ToggleOption P;
    private int Q;
    private Jo8AebRenderHelper R;
    private static final long S;
    private static final Map V;

    public Tracers() {
        long l = S ^ 0x1A43466F6BFEL;
        long l2 = l ^ 0x1BC14813A7F2L;
        super("Tracers", "Draws lines to entities", HudGraphMode.Render, l2);
        this.y = new ToggleOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.z = new ModeOption("Position", FeetBodyMode3.Feet, "Position to draw tracers to");
        this.A = new Value0Setting("Range", new int[]{0, 250}, 0, 500, 1, "Range to entities within to draw tracers to");
        this.B = new ValueSetting9("Animate", 0.0f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)\nRange has to be lower than render distance for this to function\n");
        this.C = new ToggleOption("Custom", false, "Manually pick which entities to draw tracers to by type instead of the group toggles\n'.set tracers entities add <entity>' - Add an entity\n'.set tracers entities del <entity>' - Remove an entity\n'.set tracers entities list' - List entities\n'.set tracers entities clear' - Clear entities\n");
        this.D = new ToggleOption("Players", true, "Draw tracers to players", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x582D37230A17L;
                    CallSite callSite = ZkmStringPool.a("r", (long)274333238495829906L, (long)l);
                    
                    bl = this.C.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.E = new ToggleOption("Friends", true, "Draw tracers to friends", () -> {
            boolean bl;
            long l = S ^ 0x2EA61ED26FF7L;
            long l2 = l ^ 0x6CFE00369157L;
            CallSite callSite = ZkmStringPool.a("r", (long)7244906968593821456L, (long)l);
            
            bl = this.C.a();
            if (callSite == false) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7355655861424990330L, (long)l) == false) return false;
            }
            return true;
        });
        this.F = new ToggleOption("Animals", false, "Draw tracers to animals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x5FCCA78A8C01L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8683672450592830234L, (long)l);
                    
                    bl = this.C.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.G = new ToggleOption("Monsters", false, "Draw tracers to monsters", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x60F0205C56CDL;
                    CallSite callSite = ZkmStringPool.a("r", (long)6851268597551924040L, (long)l);
                    
                    bl = this.C.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.H = new ToggleOption("Crystals", false, "Draw tracers to crystals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x792EB742FBC3L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1099086081940653276L, (long)l);
                    
                    bl = this.C.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.I = new ToggleOption("Invisibles", true, "Draw tracers to invisible entities");
        this.J = new OptionBaseSubclass7("Entities", "Entities to draw tracers to").a(new Object[]{Tracers::a});
        this.K = new ClientColorBindingImpl("Player", ISO88591CryptoHelper3.w, "Color for player tracers", this.D::a);
        this.L = new ClientColorBindingImpl("Friend", ISO88591CryptoHelper3.x, "Color for friend tracers", this.E::a);
        this.M = new ClientColorBindingImpl("Animal", ISO88591CryptoHelper3.z, "Color for animal tracers", this.F::a);
        this.N = new ClientColorBindingImpl("Monster", ISO88591CryptoHelper3.y, "Color for monster tracers", this.G::a);
        this.O = new ClientColorBindingImpl("Crystal", ISO88591CryptoHelper3.A, "Color for crystal tracers", this.H::a);
        this.P = new ToggleOption("MapColors", false, "Map changing colors to distance not time", () -> {
            boolean bl;
            long l = S ^ 0x4F1CCE0D3536L;
            CallSite callSite = ZkmStringPool.a("r", (long)4390929997381918899L, (long)l);
            
            bl = this.K.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2;
            if (callSite != false) return bl;
        
            {
                if (bl) return true;
                if (this.L.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2) return true;
            }
            if (this.M.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2) return true;
            if (this.N.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2) return true;
            if (!(this.O.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2)) return false;
            return true;
        });
        this.R = null;
        this.K.o = true;
        this.L.o = true;
        this.M.o = true;
        this.N.o = true;
        this.O.o = true;
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.Q);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper var1_1) {
        block54: {
            block53: {
                v0 = var2_2 = Tracers.S ^ 52994118487389L;
                var4_3 = v0 ^ 138238680241366L;
                var6_4 = v0 ^ 136329346109823L;
                var8_5 = v0 ^ 84836900041364L;
                var10_6 = v0 ^ 72259030452470L;
                var12_7 = v0 ^ 119575237111190L;
                var14_8 = v0 ^ 20408866461718L;
                var16_9 = v0 ^ 103199468733906L;
                var18_10 = v0 ^ 84240285728438L;
                var20_11 = v0 ^ 19467591572895L;
                var22_12 = v0 ^ 77728220830092L;
                var24_13 = ZkmStringPool.a("r", (long)-8781726717170381382L, (long)var2_2);
                
                
                if (Tracers.l.gui.hud.isHidden()) {
                    return;
                }
            
            
                this.Q = 0;
                
                v3 = this;
            
                {
                    if (v3.R != null) break block53;
                }
                this.R = new Jo8AebRenderHelper();
            }
            var25_14 = null;
            
            v6 = this.y.a();
        
            {
                if (!v6) break block54;
            }
            v9 = new Object[2];
            v9[1] = var18_10;
            v9[0] = (int)Shader.x.I.a(new Object[0]);
            ClientComponent71.e(v9);
            v10 = new Object[1];
            v10[0] = var16_9;
            var25_14 = ClientComponent71.a(v10);
        }
        var26_15 = Tracers.l.level.entitiesForRendering().iterator();
        while (true) {
            block57: {
                block56: {
                    block58: {
                        block55: {
                            if (!var26_15.hasNext()) {
                                v11 = new Object[2];
                                v11[1] = var14_8;
                                v11[0] = var1_1.b;
                                this.R.c(v11);
                                return;
                            }
                            var27_16 = (Entity)var26_15.next();
                            
                            v12 = this;
                        
                            {
                                v15 = new Object[2];
                                v15[1] = var27_16;
                                v15[0] = var6_4;
                                if (ZkmStringPool.a("\u00fd", (Object)v12, (Object)v15, (long)-8711436975330934513L, (long)var2_2) == false) continue;
                            }
                            
                            v16 = new Object[2];
                            v16[1] = var10_6;
                            v16[0] = var27_16;
                            v17 = EntityHelper11.a(v16);
                            v18 = 0.0;
                            v19 = this.z.a();
                            v20 = FeetBodyMode3.Feet;
                        
                            {
                                if (v19 != v20) break block55;
                            }
                            v23 = 0.0;
                            break block58;
                        }
                        
                        v23 = this.z.a() == FeetBodyMode3.Body ? (double)var27_16.getBbHeight() * 0.5 : (double)var27_16.getEyeHeight(var27_16.getPose());
                    
                    }
                    var28_17 = v17.add(v18, v23, 0.0);
                    var29_18 = var28_17.distanceTo(ClientComponent76.e);
                    
                    v25 = new Object[1];
                    v25[0] = var22_12;
                    if (var29_18 > (double)this.A.b(v25)) {
                        continue;
                    }
                
                    
                    v27 = new Object[1];
                    v27[0] = var12_7;
                    cfr_temp_0 = var29_18 - (double)this.A.a(v27);
                    v28 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                
                    if (v28 < 0) continue;
                    ++this.Q;
                    v30 = new Object[1];
                    v30[0] = var22_12;
                    var31_19 = (1.0 - (double)this.B.a(new Object[0]).floatValue()) * (double)this.A.b(v30);
                    var33_20 = 1.0;
                    
                    v31 = var29_18 == var31_19 ? 0 : (var29_18 > var31_19 ? 1 : -1);
                
                    {
                        if (v31 <= 0) break block56;
                        v35 = this;
                    }
                    v36 = new Object[1];
                    v36[0] = var22_12;
                    v37 = v35.A.b(v36);
                    var35_22 = (double)v37 - var31_19;
                    if (var35_22 > 0.0) {
                        var33_20 = Math.max(0.0, 1.0 - (var29_18 - var31_19) / var35_22);
                    }
                }
                v38 = new Object[2];
                v38[1] = var27_16;
                v38[0] = var8_5;
                var35_21 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-8659507408468687621L, (long)var2_2);
                
                if (this.P.a().booleanValue()) {
                    v39 = var35_21;
                }
                ** GOTO lbl223
            
                var37_24 = v39.b;
                if (!(var37_24 instanceof ISO88591CryptoHelper2)) ** GOTO lbl223
                var36_23 = (ISO88591CryptoHelper2)var37_24;
                v41 = new Object[1];
                v41[0] = var22_12;
                var37_25 = Mth.clamp((double)(var29_18 / (double)this.A.b(v41)), (double)0.0, (double)1.0);
                v42 = new Object[2];
                v42[1] = var20_11;
                v42[0] = Float.valueOf((float)var37_25);
                var39_27 = var36_23.b(v42);
                var40_28 = var35_21.c * (float)var33_20;
                
                v43 = new Object[10];
                v43[9] = Float.valueOf(var40_28);
                v43[8] = Float.valueOf(var40_28);
                v43[7] = var39_27;
                v43[6] = var28_17.z;
                v43[5] = var4_3;
                v43[4] = var28_17.y;
                v43[3] = var28_17.x;
                v43[2] = ClientComponent76.e.z;
                v43[1] = ClientComponent76.e.y;
                v43[0] = ClientComponent76.e.x;
                this.R.p(v43);
                if (var25_14 == null) break block57;
            
                v45 = new Object[10];
                v45[9] = Float.valueOf(var40_28);
                v45[8] = Float.valueOf(var40_28);
                v45[7] = var39_27;
                v45[6] = var28_17.z;
                v45[5] = var4_3;
                v45[4] = var28_17.y;
                v45[3] = var28_17.x;
                v45[2] = ClientComponent76.e.z;
                v45[1] = ClientComponent76.e.y;
                v45[0] = ClientComponent76.e.x;
                var25_14.p(v45);
            }
            
            continue;
lbl223:
            // 2 sources

            v46 = var35_21;
        
            var37_26 = v46.c * (float)var33_20;
            
            v48 = new Object[10];
            v48[9] = Float.valueOf(var37_26);
            v48[8] = Float.valueOf(var37_26);
            v48[7] = var35_21.b;
            v48[6] = var28_17.z;
            v48[5] = var4_3;
            v48[4] = var28_17.y;
            v48[3] = var28_17.x;
            v48[2] = ClientComponent76.e.z;
            v48[1] = ClientComponent76.e.y;
            v48[0] = ClientComponent76.e.x;
            this.R.p(v48);
            if (var25_14 == null) continue;
        
            v50 = new Object[10];
            v50[9] = Float.valueOf(var37_26);
            v50[8] = Float.valueOf(var37_26);
            v50[7] = var35_21.b;
            v50[6] = var28_17.z;
            v50[5] = var4_3;
            v50[4] = var28_17.y;
            v50[3] = var28_17.x;
            v50[2] = ClientComponent76.e.z;
            v50[1] = ClientComponent76.e.y;
            v50[0] = ClientComponent76.e.x;
            var25_14.p(v50);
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
        EntityType entityType3;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block16: {
            long l4 = l3 = S ^ 0x976DDF4D5A4L;
            l2 = l4 ^ 0x5720DFFE1A4DL;
            l = l4 ^ 0x2139B2EDD57AL;
            callSite = ZkmStringPool.a("r", (long)-2389103181634218685L, (long)l3);
            
            entityType3 = entityType;
            entityType2 = EntityTypes.PLAYER;
            if (callSite == false) break block16;
        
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
        if (callSite == false) return bl;
    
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
        long l2 = (l = S ^ l) ^ 0x18B1BCD4823EL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.J.i(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block92: {
            block91: {
                block88: {
                    block89: {
                        block90: {
                            block83: {
                                block84: {
                                    block85: {
                                        block87: {
                                            block86: {
                                                block81: {
                                                    block82: {
                                                        var3_2 = (Long)var1_1[0];
                                                        var2_3 = (Entity)var1_1[1];
                                                        v0 = var3_2 = Tracers.S ^ var3_2;
                                                        var5_4 = v0 ^ 121732943077085L;
                                                        var7_5 = v0 ^ 98847517640725L;
                                                        var9_6 = v0 ^ 88132907365569L;
                                                        var11_7 = v0 ^ 53716649626654L;
                                                        var13_8 = v0 ^ 18857650856124L;
                                                        var15_9 = ZkmStringPool.a("r", (long)-2865480103685487513L, (long)var3_2);
                                                        
                                                        v1 = this.I.a();
                                                        if (var15_9 != false) break block81;
                                                        if (v1) break block82;
                                                        ** GOTO lbl20
                                                    
                                                    }
                                                    v1 = this.C.a();
                                                }
                                                
                                                v3 = var15_9;
lbl43:
                                                // 2 sources

                                                if (var3_2 <= 0L) ** GOTO lbl136
                                                if (v3 != false) break block83;
                                                if (!v1) break block84;
                                                ** GOTO lbl50
                                            
                                                var16_10 = (Player)var2_3;
                                                
                                                if (var3_2 >= 0L && var2_3 == Tracers.l.player) {
                                                    return false;
                                                }
                                            
                                                
                                                v12 = new Object[2];
                                                v12[1] = var5_4;
                                                v12[0] = var16_10;
                                                v13 /* !! */  = ZkmStringPool.a("r", (Object)v12, (long)-2832785929446969024L, (long)var3_2);
                                                v14 = var15_9;
                                                if (var3_2 >= 0L) {
                                                    if (v14 != false) break block86;
                                                    if (v13 /* !! */  != false) {
                                                        return false;
                                                    }
                                                }
                                                ** GOTO lbl94
                                            
                                                v17 = new Object[2];
                                                v17[1] = var13_8;
                                                v17[0] = EntityTypes.PLAYER;
                                                v13 /* !! */  = (CallSite)this.J.i(v17);
                                            }
                                            
                                            v14 = var15_9;
lbl94:
                                            // 2 sources

                                            if (var3_2 > 0L) {
                                                if (v14 != false) break block87;
                                                if (v13 /* !! */  == false) {
                                                    return false;
                                                }
                                            }
                                            ** GOTO lbl113
                                        
                                            v20 = new Object[2];
                                            v20[1] = var9_6;
                                            v20[0] = var2_3;
                                            v13 /* !! */  = ZkmStringPool.a("r", (Object)v20, (long)-2844084505334895582L, (long)var3_2);
                                        }
                                        
                                        v14 = var15_9;
lbl113:
                                        // 2 sources

                                        if (v14 != false) return (boolean)v13 /* !! */ ;
                                        if (v13 /* !! */  != false) {
                                            return this.E.a();
                                        }
                                    
                                        v13 /* !! */  = (CallSite)true;
                                        return (boolean)v13 /* !! */ ;
                                    }
                                    v23 = new Object[2];
                                    v23[1] = var13_8;
                                    v23[0] = var2_3.getType();
                                    v8 = this.J.i(v23);
                                    return v8;
                                }
                                v1 = var2_3 instanceof Player;
                            }
                            
                            v3 = var15_9;
lbl136:
                            // 2 sources

                            if (var3_2 > 0L) {
                                if (v3 != false) break block88;
                                if (!v1) break block89;
                            }
                            ** GOTO lbl192
                        
                            var16_11 = (Player)var2_3;
                            
                            if (var3_2 >= 0L && var2_3 == Tracers.l.player) {
                                return false;
                            }
                        
                            
                            v26 = new Object[2];
                            v26[1] = var5_4;
                            v26[0] = var16_11;
                            v27 /* !! */  = ZkmStringPool.a("r", (Object)v26, (long)-2832785929446969024L, (long)var3_2);
                            v28 = var15_9;
                            if (var3_2 > 0L) {
                                if (v28 != false) break block90;
                                if (v27 /* !! */  != false) {
                                    return false;
                                }
                            }
                            ** GOTO lbl176
                        
                            v31 = new Object[2];
                            v31[1] = var9_6;
                            v31[0] = var2_3;
                            v27 /* !! */  = ZkmStringPool.a("r", (Object)v31, (long)-2844084505334895582L, (long)var3_2);
                        }
                        
                        v28 = var15_9;
lbl176:
                        // 2 sources

                        if (v28 != false) return (boolean)v27 /* !! */ ;
                        if (v27 /* !! */  != false) {
                            return this.E.a();
                        }
                    
                        v27 /* !! */  = (CallSite)true;
                        return (boolean)v27 /* !! */ ;
                    }
                    v1 = var2_3 instanceof EndCrystal;
                }
                
                v3 = var15_9;
lbl192:
                // 2 sources

                if (var3_2 > 0L) {
                    if (v3 != false) break block91;
                    if (v1) {
                        return this.H.a();
                    }
                }
                ** GOTO lbl211
            
                v36 = new Object[2];
                v36[1] = var11_7;
                v36[0] = var2_3;
                v1 = EntityHelper15.a(v36);
            }
            
            v3 = var15_9;
lbl211:
            // 2 sources

            if (var3_2 >= 0L) {
                if (v3 != false) break block92;
                if (v1) {
                    return this.F.a();
                }
            }
            ** GOTO lbl230
        
            v39 = new Object[2];
            v39[1] = var7_5;
            v39[0] = var2_3;
            v1 = EntityHelper15.b(v39);
        }
        
        v3 = var15_9;
lbl230:
        // 2 sources

        if (v3 != false) return v1;
        if (v1 == false) return false;
        return this.G.a();
    
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private StringState9 a(Object[] var1_1) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        block21: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (Entity)var1_1[1];
                            v0 = var2_2 = Tracers.S ^ var2_2;
                            var5_4 = v0 ^ 122267993910270L;
                            var7_5 = v0 ^ 113237045008170L;
                            var9_6 = v0 ^ 6665363845109L;
                            var11_7 = ZkmStringPool.a("r", (long)-301473091436566644L, (long)var2_2);
                            v1 = var4_3 instanceof Player;
                            if (var11_7 != false) break block21;
                            
                            if (v1) {
                            }
                        
                            v3 = new Object[2];
                            v3[1] = var7_5;
                            v3[0] = var4_3;
                            if (ZkmStringPool.a("r", (Object)v3, (long)-329608421740965943L, (long)var2_2) == false) return this.K.a(new Object[0]);
                            return this.L.a(new Object[0]);
                            {
                                catch (MatchException v4) {
                                    
                                    throw ZkmStringPool.a("r", (Object)v4, (long)-339824519695502753L, (long)var2_2);
                                
                                }
                            }
                            v1 = var4_3 instanceof EndCrystal;
                        }
                        
                        v6 = var11_7;
                        if (var2_2 < 0L) ** GOTO lbl56
                        if (v6 != false) break block22;
                    
                        if (!v1) break block23;
                        return this.O.a(new Object[0]);
                    }
                    v9 = new Object[2];
                    v9[1] = var9_6;
                    v9[0] = var4_3;
                    v1 = EntityHelper15.a(v9);
                }
                
                if (var2_2 < 0L) break block24;
                v6 = var11_7;
lbl56:
                // 2 sources

                if (v6 != false) break block24;
            
                if (!v1) break block25;
                return this.M.a(new Object[0]);
            }
            v12 = new Object[2];
            v12[1] = var5_4;
            v12[0] = var4_3;
            v1 = EntityHelper15.b(v12);
        }
        
        if (!v1) return ISO88591CryptoHelper3.a;
        return this.N.a(new Object[0]);
    
    }

    static {
        S = 130040281370048L;
        V = new HashMap(13);
        x = new Tracers();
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

