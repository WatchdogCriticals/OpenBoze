/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BlastProofBedrockMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PathBaritoneMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent147;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.BlockHelper10;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.data.ClientData46;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class HoleTP
extends Module {
    public static final HoleTP x;
    private final ModeOption y;
    private final ModeOption z;
    private final ValueSetting2 A;
    private final ValueSetting9 B;
    private final SliderOption C;
    private final ValueSetting2 D;
    private final SliderOption E;
    private final ValueSetting2 F;
    private final SliderOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ClientData46 J;
    private final BlockPos.MutableBlockPos K;
    private ClientComponent147 L;
    private ArrayList M;
    private int N;
    private boolean O;
    private boolean P;
    private final LongState16 Q;
    private static final long R;
    private static final Map U;

    public HoleTP() {
        long l;
        long l2 = l = R ^ 0x531503365D0DL;
        long l3 = l2 ^ 0x7F39795B749CL;
        long l4 = l2 ^ 0x22EC2BD0C37FL;
        super("HoleTP", "Get into holes easier", HudGraphMode.Movement, l4);
        this.y = new ModeOption("Mode", PathBaritoneMode.Path, "Mode for HoleTP\n - Normal: Normal hole tp\n - Path: Physics-based path walking\n - Baritone: Baritone with timer\nNote: Baritone only works when Baritone is loaded\n");
        this.z = new ModeOption("Blocks", BlastProofBedrockMode.BlastProof, "Blocks that count as hole walls\n - BlastProof: Obsidian, Bedrock, etc. (blast resistance >= 600)\n - Bedrock: Only unbreakable blocks (bedrock, etc.)\n - Any: Any solid block that blocks movement\n");
        this.A = new ValueSetting2("Range", 10, 5, 25, 1, "Range for detecting holes", () -> {
            boolean bl;
            long l = R ^ 0x271513B51486L;
            
            bl = this.y.a() != PathBaritoneMode.Normal;
        
            return bl;
        });
        this.B = new ValueSetting9("Timer", 1.0f, 1.0f, 10.0f, 0.1f, "Timer speed multiplier", () -> {
            boolean bl;
            PathBaritoneMode pathBaritoneMode;
            Enum enum_;
            CallSite callSite;
            long l;
            block10: {
                l = R ^ 0x18BFEC8E80E4L;
                callSite = ZkmStringPool.a("r", (long)-2795434709548681532L, (long)l);
                
                enum_ = this.y.a();
                pathBaritoneMode = PathBaritoneMode.Path;
                if (callSite == null) break block10;
            
                {
                    if (enum_ == pathBaritoneMode) return true;
                }
                enum_ = this.y.a();
                pathBaritoneMode = PathBaritoneMode.Baritone;
            }
            
            if (enum_ != pathBaritoneMode) return false;
        
            {
                bl = BaritoneBlockHelper.a();
                if (callSite == null) return bl;
            }
            if (!bl) return false;
            return true;
        });
        this.C = new SliderOption("Timeout", 5.0, 0.5, 20.0, 0.1, "Timeout for baritone in seconds", () -> {
            boolean bl;
            long l = R ^ 0x875D18CF7B8L;
            CallSite callSite = ZkmStringPool.a("r", (long)-5879292927505612392L, (long)l);
            
            if (this.y.a() != PathBaritoneMode.Baritone) return false;
        
            {
                bl = BaritoneBlockHelper.a();
                if (callSite == null) return bl;
            }
            if (!bl) return false;
            return true;
        });
        this.D = new ValueSetting2("Height", 3, 1, 10, 1, "Max height for detecting holes", () -> {
            boolean bl;
            long l = R ^ 0x287317C16E4L;
            
            bl = this.y.a() == PathBaritoneMode.Normal;
        
            return bl;
        });
        this.E = new SliderOption("PullInwards", 0.0, 0.0, 1.0, 0.01, "Horizontal velocity added towards nearby holes\nSet to 0 to disable\n", () -> {
            boolean bl;
            long l = R ^ 0x27AE2AE9E369L;
            
            bl = this.y.a() == PathBaritoneMode.Normal;
        
            return bl;
        });
        this.F = new ValueSetting2("Range", 3, 1, 5, 1, "Horizontal range for pulling towards holes", () -> {
            HoleTP holeTP;
            CallSite callSite;
            long l;
            block7: {
                l = R ^ 0x36C07ED20128L;
                callSite = ZkmStringPool.a("r", (long)6411068197164889864L, (long)l);
                
                holeTP = this;
                if (callSite == null) break block7;
            
                {
                    if (holeTP.y.a() != PathBaritoneMode.Normal) return 0 != 0;
                }
                holeTP = this;
            }
            
            double d = holeTP.E.a(new Object[0]) - 0.0;
            int n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            if (callSite == null) return n != 0;
            if (n <= 0) return 0 != 0;
            return 1 != 0;
        
        }, this.E, l3);
        this.G = new SliderOption("PullDown", 0.0, 0.0, 1.0, 0.01, "Pull down into holes", () -> {
            boolean bl;
            long l = R ^ 0x4032FB97893DL;
            
            bl = this.y.a() == PathBaritoneMode.Normal;
        
            return bl;
        });
        this.H = new ToggleOption("DisableSpeed", true, "Disable speed module after anchoring", () -> {
            boolean bl;
            long l = R ^ 0x4F4657435D31L;
            
            bl = this.y.a() == PathBaritoneMode.Normal;
        
            return bl;
        });
        this.I = new ToggleOption("LagBackDisable", true, "Disable on lag-back");
        this.J = new ClientData46(false, true, true, false);
        this.K = new BlockPos.MutableBlockPos();
        this.L = null;
        this.M = null;
        this.N = 0;
        this.O = false;
        this.P = false;
        this.Q = new LongState16();
    }

    @Override
    public void l() {
        long l = R ^ 0x72BF5F2D5E3EL;
        long l2 = l ^ 0x1F21F70CD984L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l2;
        ModuleHelper5.b(objectArray);
        this.O = false;
        this.L = null;
        this.M = null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=800)
    public void a(BooleanState var1_1) {
        block174: {
            block172: {
                block171: {
                    block170: {
                        block169: {
                            block168: {
                                block167: {
                                    block166: {
                                        block165: {
                                            block164: {
                                                block163: {
                                                    block162: {
                                                        var2_2 = HoleTP.R ^ 56006840024865L;
                                                        var4_3 = ZkmStringPool.a("r", (long)-6417149262671460095L, (long)var2_2);
                                                        
                                                        if (this.O == false) return;
                                                        ** GOTO lbl9
                                                    
                                                        
                                                        
                                                        if (v1.y.a() != PathBaritoneMode.Path) return;
                                                    
                                                        v4 = this;
                                                    
                                                        
                                                        
                                                        if (v4.M == null) {
                                                            return;
                                                        }
                                                    
                                                    
                                                        
                                                        if (this.N >= this.M.size()) {
                                                            return;
                                                        }
                                                    
                                                        
                                                        v10 = HoleTP.l.player.onGround();
                                                    
                                                        if (!v10) ** GOTO lbl51
                                                        var5_4 = BlockPos.containing((double)HoleTP.l.player.getX(), (double)(HoleTP.l.player.getY() + 0.5), (double)HoleTP.l.player.getZ());
                                                        
                                                        break block162;
lbl51:
                                                        // 1 sources

                                                        v12 = HoleTP.l.player;
                                                    
                                                        var5_4 = BlockPos.containing((Position)v12.position());
                                                    }
                                                    var6_5 = (BlockHelper10)this.M.get(this.N);
                                                    var7_6 = this.M.indexOf(var5_4);
                                                    
                                                    if (var5_4.equals((Object)var6_5)) {
                                                    }
                                                    ** GOTO lbl144
                                                
                                                    var8_7 = 0;
                                                    
                                                    if (this.N + 1 >= this.M.size()) break block163;
                                                
                                                    var9_8 = (BlockHelper10)this.M.get(this.N + 1);
                                                    
                                                    if (var9_8.getX() != var6_5.getX()) ** GOTO lbl-1000
                                                    ** GOTO lbl78
                                                
                                                    
                                                    
                                                    if (v17 == v18) {
                                                    }
                                                    ** GOTO lbl-1000
                                                
                                                    v21 = var9_8.getY();
                                                    ** GOTO lbl95
                                                
                                                    if (v21 > v23) {
                                                        v25 = 1;
                                                    } else lbl-1000:
                                                    // 3 sources

                                                    {
                                                        v25 = 0;
                                                    }
                                                    var8_7 = v25;
                                                }
                                                
                                                
                                                if (var8_7 != 0) {
                                                }
                                                ** GOTO lbl123
                                            
                                                v27 = HoleTP.l.player.onGround();
                                                ** GOTO lbl117
                                            
                                                
                                                if (v32 >= this.M.size()) {
                                                    return;
                                                }
                                            
                                                var6_5 = (BlockHelper10)this.M.get(this.N);
                                            }
                                            
                                            break block165;
lbl144:
                                            // 1 sources

                                            v35 = var7_6;
                                        
                                            
                                            if (v35 <= this.N) break block165;
                                        
                                            var8_7 = var7_6 + 1;
                                            
                                            if (var8_7 >= this.M.size()) break block165;
                                        
                                            var9_8 = (BlockHelper10)this.M.get(var8_7);
                                            var10_10 = (BlockHelper10)this.M.get(var7_6);
                                            
                                            if (var9_8.getX() != var10_10.getX()) ** GOTO lbl-1000
                                            ** GOTO lbl167
                                        
                                            
                                            
                                            if (v40 == v41) {
                                            }
                                            ** GOTO lbl-1000
                                        
                                            v44 = var9_8.getY();
                                            ** GOTO lbl184
                                        
                                            if (v44 > v46) {
                                                v48 = true;
                                            } else lbl-1000:
                                            // 3 sources

                                            {
                                                v48 = false;
                                            }
                                            var11_12 = v48;
                                            
                                            v49 = var11_12;
                                            if (!v49) ** GOTO lbl212
                                            ** GOTO lbl200
                                        
                                            
                                            if (v56 >= this.M.size()) {
                                                return;
                                            }
                                        
                                            var6_5 = (BlockHelper10)this.M.get(this.N);
                                        }
                                        var1_1.b = false;
                                        var1_1.c = false;
                                        var1_1.d = false;
                                        var1_1.e = false;
                                        var1_1.f = false;
                                        var1_1.h = true;
                                        
                                        v59 = var6_5.getX();
                                    
                                        
                                        if (var5_4.getX() != v59) ** GOTO lbl255
                                        v61 = var5_4.getZ();
                                        ** GOTO lbl249
                                    
                                    }
                                    v64 = 0;
                                }
                                var8_7 = v64;
                                
                                if (var5_4.getY() >= var6_5.getY()) break block168;
                                ** GOTO lbl269
                            
                            }
                            v67 = false;
                        }
                        var9_9 = v67;
                        
                        if (var5_4.getY() <= var6_5.getY()) break block170;
                        ** GOTO lbl283
                    
                    }
                    v70 = false;
                }
                var10_11 = v70;
                
                if (var8_7 == 0) break block172;
            
                var11_13 = (double)var6_5.getX() + 0.5 - HoleTP.l.player.getX();
                var13_14 = (double)var6_5.getZ() + 0.5 - HoleTP.l.player.getZ();
                var15_15 = (float)Math.toDegrees(Math.atan2(-var11_13, var13_14));
                HoleTP.l.player.setYRot(var15_15);
            }
            
            
            if (var8_7 != 0) {
            }
            ** GOTO lbl325
        
            var1_1.b = true;
            v74 = HoleTP.l.player.onGround();
            ** GOTO lbl314
        
            
            if (var9_9 == false) return;
            var1_1.f = true;
            return;
        
            
            
            if (v78) {
            }
            ** GOTO lbl346
        
            if (HoleTP.l.player.onGround() == false) return;
            ** GOTO lbl341
        
            
            
            if (v83 == false) return;
        
        
            while (true) {
                if (++this.N >= this.M.size() - 1) break block174;
                {
                    catch (MatchException v87) {
                        
                        throw ZkmStringPool.a("r", (Object)v87, (long)-6584008627191443439L, (long)var2_2);
                    
                    }
                }
                v89 = ((BlockHelper10)this.M.get(this.N)).below().equals(this.M.get(this.N + 1));
                if (v89) {
                    continue;
                }
                break;
            }
            catch (MatchException v90) {
                
                throw ZkmStringPool.a("r", (Object)v90, (long)-6584008627191443439L, (long)var2_2);
            
            }
        }
        
        if (HoleTP.l.player.onGround() == false) return;
        var1_1.b = true;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=600)
    public void a(ModuleState17 var1_1) {
        block150: {
            block151: {
                block149: {
                    block148: {
                        block147: {
                            block146: {
                                block144: {
                                    block145: {
                                        block143: {
                                            block142: {
                                                block140: {
                                                    block141: {
                                                        v0 = var2_2 = HoleTP.R ^ 27313132081610L;
                                                        var4_3 = v0 ^ 128960648746608L;
                                                        var6_4 = v0 ^ 20857248173150L;
                                                        var8_5 = v0 ^ 125387684375903L;
                                                        var10_6 = v0 ^ 1626183809566L;
                                                        var12_7 = v0 ^ 136966379930368L;
                                                        var14_8 = v0 ^ 1347483801617L;
                                                        var16_9 = v0 ^ 2359736013540L;
                                                        v1 = v0 ^ 139691527270275L;
                                                        var18_10 = v1 >>> 8;
                                                        var20_11 = (int)(v1 << 56 >>> 56);
                                                        var21_12 = v0 ^ 119462061548228L;
                                                        var23_13 = v0 ^ 112688225931039L;
                                                        var25_14 = v0 ^ 5048192462245L;
                                                        var27_15 = v0 ^ 6749761727376L;
                                                        var29_16 = v0 ^ 132656989588025L;
                                                        var31_17 = v0 ^ 18375729762034L;
                                                        var34_18 = (int)Math.floor(HoleTP.l.player.getX());
                                                        var35_19 = (int)Math.floor(HoleTP.l.player.getY());
                                                        var33_20 = ZkmStringPool.a("r", (long)5195639504144836586L, (long)var2_2);
                                                        var36_21 = (int)Math.floor(HoleTP.l.player.getZ());
                                                        
                                                        v2 = new Object[2];
                                                        v2[1] = this;
                                                        v2[0] = var4_3;
                                                        ModuleHelper5.b(v2);
                                                        v3 = this.y.a();
                                                        v4 = PathBaritoneMode.Baritone;
                                                    
                                                        {
                                                            if (v3 != v4) ** GOTO lbl-1000
                                                            ** if (BaritoneBlockHelper.a()) goto lbl58
                                                        }
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            v9 = new Object[2];
                                                            v9[1] = var23_13;
                                                            v9[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)5295964774747970335L, (long)var2_2), "Baritone is required for Baritone mode", GuiIcon.WARNING, YellowRedMode.Red);
                                                            ClientComponent145.a(v9);
                                                            v10 = new Object[2];
                                                            v10[1] = var6_4;
                                                            v10[0] = false;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)5474753015254251934L, (long)var2_2);
                                                            return;
                                                        }
lbl58:
                                                        // 1 sources

                                                        
                                                        v11 = this.P;
                                                    
                                                        
                                                        if (!v11) break block140;
                                                    
                                                        {
                                                            v18 = new Object[1];
                                                            v18[0] = var27_15;
                                                            if (BaritoneBlockHelper.c(v18)) break block141;
                                                        }
                                                        this.P = false;
                                                        v19 = new Object[2];
                                                        v19[1] = var6_4;
                                                        v19[0] = false;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)5474753015254251934L, (long)var2_2);
                                                        return;
                                                    }
                                                    
                                                    v20 = new Object[2];
                                                    v20[1] = this.C.a(new Object[0]) * 1000.0;
                                                    v20[0] = var14_8;
                                                    v21 = this.Q.a(v20);
                                                
                                                    
                                                    if (v21) {
                                                        v23 = new Object[2];
                                                        v23[1] = var23_13;
                                                        v23[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)5295964774747970335L, (long)var2_2), "Baritone timeout", GuiIcon.WARNING, YellowRedMode.Red);
                                                        ClientComponent145.a(v23);
                                                        v24 = new Object[2];
                                                        v24[1] = var31_17;
                                                        v24[0] = "stop";
                                                        BaritoneBlockHelper.a(v24);
                                                        v25 = new Object[2];
                                                        v25[1] = var6_4;
                                                        v25[0] = false;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)5474753015254251934L, (long)var2_2);
                                                        return;
                                                    }
                                                
                                                    v28 = new Object[4];
                                                    v28[3] = var10_6;
                                                    v28[2] = (double)this.B.a(new Object[0]).floatValue();
                                                    v28[1] = 15;
                                                    v28[0] = this;
                                                    ModuleHelper5.a(v28);
                                                    return;
                                                }
                                                v29 = new Object[4];
                                                v29[3] = var25_14;
                                                v29[2] = var36_21;
                                                v29[1] = var35_19;
                                                v29[0] = var34_18;
                                                var37_22 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)5260068386920669922L, (long)var2_2);
                                                
                                                
                                                if (var37_22 == null) break block142;
                                            
                                                v31 = new Object[2];
                                                v31[1] = var37_22;
                                                v31[0] = var16_9;
                                                BaritoneBlockHelper.f(v31);
                                                this.P = true;
                                                this.Q.a(new Object[0]);
                                                break block143;
                                            
                                            }
                                            v34 = new Object[2];
                                            v34[1] = var23_13;
                                            v34[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)5295964774747970335L, (long)var2_2), "No holes found", GuiIcon.WARNING, YellowRedMode.Red);
                                            ClientComponent145.a(v34);
                                            v35 = new Object[2];
                                            v35[1] = var6_4;
                                            v35[0] = false;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)5474753015254251934L, (long)var2_2);
                                        }
                                        
                                        return;
                                    
lbl-1000:
                                        // 1 sources

                                        {
                                            v38 = this.y.a();
                                        }
                                        if (v38 != PathBaritoneMode.Path) ** GOTO lbl-1000
                                        
                                        
                                        if (this.L == null) break block144;
                                    
                                    
                                        {
                                            v43 = new Object[1];
                                            v43[0] = var29_16;
                                            this.L.a(v43);
                                            v44 = this.L.r(new Object[0]);
                                            if (!v44) break block145;
                                        }
                                        v45 = new Object[2];
                                        v45[1] = var23_13;
                                        v45[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)5295964774747970335L, (long)var2_2), "Unable to find path", GuiIcon.WARNING, YellowRedMode.Red);
                                        ClientComponent145.a(v45);
                                        this.L = null;
                                        v46 = new Object[2];
                                        v46[1] = var6_4;
                                        v46[0] = false;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)5474753015254251934L, (long)var2_2);
                                        return;
                                    }
                                    
                                    v47 = this.L.q(new Object[0]);
                                
                                    
                                    if (v47 == false) return;
                                    v49 = new Object[1];
                                    v49[0] = var12_7;
                                    this.M = this.L.b(v49);
                                    this.L = null;
                                    this.N = 0;
                                    v50 = this;
                                
                                    v50.O = true;
                                    return;
                                }
                                
                                
                                if (!this.O) break block146;
                            
                            
                                {
                                    if (this.M == null) break block146;
                                }
                                v58 = new Object[4];
                                v58[3] = var10_6;
                                v58[2] = (double)this.B.a(new Object[0]).floatValue();
                                v58[1] = 15;
                                v58[0] = this;
                                ModuleHelper5.a(v58);
                                if (this.N < this.M.size()) return;
                                this.O = false;
                                this.M = null;
                                v59 = new Object[2];
                                v59[1] = var6_4;
                                v59[0] = false;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v59, (long)5474753015254251934L, (long)var2_2);
                                return;
                            }
                            v60 = new Object[4];
                            v60[3] = var25_14;
                            v60[2] = var36_21;
                            v60[1] = var35_19;
                            v60[0] = var34_18;
                            var37_23 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v60, (long)5260068386920669922L, (long)var2_2);
                            
                            
                            if (var37_23 == null) break block147;
                        
                            this.L = new ClientComponent147((BlockPos)var37_23, var18_10, this.J, (byte)var20_11);
                            break block148;
                        
                        }
                        v64 = new Object[2];
                        v64[1] = var23_13;
                        v64[0] = new ClientComponent144((String)ZkmStringPool.a("\u00fd", (Object)this, (long)5295964774747970335L, (long)var2_2), "No holes found", GuiIcon.WARNING, YellowRedMode.Red);
                        ClientComponent145.a(v64);
                        v65 = new Object[2];
                        v65[1] = var6_4;
                        v65[0] = false;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v65, (long)5474753015254251934L, (long)var2_2);
                    }
                    
                    return;
                
lbl-1000:
                    // 1 sources

                    {
                        cfr_temp_0 = HoleTP.l.player.getY() - (double)var35_19 - 0.0;
                        if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) != false) break block149;
                    }
                    v73 = new Object[4];
                    v73[3] = var36_21;
                    v73[2] = var8_5;
                    v73[1] = var35_19;
                    v73[0] = var34_18;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v73, (long)5376392527936500549L, (long)var2_2) != false) {
                        v74 = this.H.a();
                        if (v74) {
                            v75 = new Object[2];
                            v75[1] = var6_4;
                            v75[0] = false;
                            ZkmStringPool.a("\u00fd", (Object)Speed.x, (Object)v75, (long)5474753015254251934L, (long)var2_2);
                        }
                        v76 = new Object[2];
                        v76[1] = var6_4;
                        v76[0] = false;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v76, (long)5474753015254251934L, (long)var2_2);
                        return;
                    }
                }
                var37_24 = false;
                var38_25 = var35_19;
                for (var39_26 = 0; var39_26 < this.D.a(new Object[0]); --var35_19, ++var39_26) {
                    
                    
                    v77 = var35_19;
                
                
                    {
                        if (v77 <= 0) break;
                        v82 = new Object[3];
                        v82[2] = var36_21;
                        v82[1] = var35_19;
                        v82[0] = var34_18;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v82, (long)5437629648387425313L, (long)var2_2) == false) break;
                    }
                    v83 = new Object[4];
                    v83[3] = var36_21;
                    v83[2] = var8_5;
                    v83[1] = var35_19;
                    v83[0] = var34_18;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v83, (long)5376392527936500549L, (long)var2_2) == false) continue;
                
                    var37_24 = true;
                    
                    break;
                
                }
                
                
                if (!var37_24) break block150;
            
            
                {
                    v90 = this.H.a();
                    if (!v90) break block151;
                }
                v91 = new Object[2];
                v91[1] = var6_4;
                v91[0] = false;
                ZkmStringPool.a("\u00fd", (Object)Speed.x, (Object)v91, (long)5474753015254251934L, (long)var2_2);
            }
            var39_27 = Mth.clamp((double)((double)var34_18 + 0.5 - HoleTP.l.player.getX()), (double)-0.0525, (double)0.0525);
            var41_29 = Mth.clamp((double)((double)var36_21 + 0.5 - HoleTP.l.player.getZ()), (double)-0.0525, (double)0.0525);
            var1_1.f = true;
            var1_1.e = new Vec3(var39_27, var1_1.e.y, var41_29);
            HoleTP.l.player.setDeltaMovement(HoleTP.l.player.getDeltaMovement().subtract(0.0, this.G.a(new Object[0]).doubleValue(), 0.0));
            return;
        }
        
        cfr_temp_1 = this.E.a(new Object[0]) - 0.0;
        v92 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
    
        if (v92 <= 0) return;
        v94 = new Object[4];
        v94[3] = var36_21;
        v94[2] = var38_25;
        v94[1] = var34_18;
        v94[0] = var21_12;
        var39_28 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v94, (long)5338853513008770827L, (long)var2_2);
        
        if (var39_28 == null) return;
    
        var40_30 = (double)var39_28.getX() + 0.5 - HoleTP.l.player.getX();
        var42_31 = (double)var39_28.getZ() + 0.5 - HoleTP.l.player.getZ();
        var44_32 = Math.sqrt(var40_30 * var40_30 + var42_31 * var42_31);
        
        v96 = var44_32;
        v97 = 0.0;
    
        {
            if (!(v96 > v97)) return;
        }
        var46_33 = Math.min(this.E.a(new Object[0]), var44_32);
        var48_34 = var1_1.e.x + var40_30 / var44_32 * var46_33;
        var50_35 = var1_1.e.z + var42_31 / var44_32 * var46_33;
        
        
        if (HoleTP.l.level.noCollision((Entity)HoleTP.l.player, HoleTP.l.player.getBoundingBox().move(var48_34, 0.0, var50_35)) == false) return;
    
        var1_1.f = true;
    
        var1_1.e = new Vec3(var48_34, var1_1.e.y, var50_35);
    }

    /*
     * Exception decompiling
     */
    private BlockPos a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    private boolean a(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        l = R ^ l;
        double d3 = Math.sqrt(d * d + d2 * d2);
        int n = Math.max(1, (int)Math.ceil(d3 / 0.25));
        CallSite callSite2 = ZkmStringPool.a("r", (long)8854057863581078831L, (long)l);
        int n2 = 1;
        do {
            block9: {
                block10: {
                    if (n2 > n) return true;
                    double d4 = (double)n2 / (double)n;
                    
                    callSite = callSite2;
                    if (l < 0L) continue;
                    if (callSite == null) break block9;
                
                    {
                        boolean bl = HoleTP.l.level.noCollision((Entity)HoleTP.l.player, HoleTP.l.player.getBoundingBox().move(d * d4, 0.0, d2 * d4));
                        if (callSite2 == null) return bl;
                        if (bl) break block10;
                        return false;
                    }
                }
                ++n2;
            }
            callSite = callSite2;
        } while (callSite != null);
        return true;
    }

    /*
     * Exception decompiling
     */
    private BlockPos b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        block20: {
            boolean bl;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            long l4;
            block19: {
                long l5 = l4 = R ^ 0x697D3C6EA700L;
                l3 = l5 ^ 0x63525D39FA94L;
                l2 = l5 ^ 0x3331D0F23E04L;
                l = l5 ^ 0x17D72C4AF9D5L;
                callSite = ZkmStringPool.a("r", (long)-85305388040351456L, (long)l4);
                
                bl = moduleState10.c instanceof ClientboundPlayerPositionPacket;
                if (callSite == null) break block19;
            
                {
                    if (!bl) break block20;
                    bl = this.I.a();
                }
            }
            if (bl) {
                block23: {
                    Object object;
                    block24: {
                        block22: {
                            block21: {
                                HoleTP holeTP = this;
                                
                                if (callSite == null) break block21;
                            
                                {
                                    if (holeTP.M == null) break block22;
                                }
                                this.M = null;
                                holeTP = this;
                            }
                            holeTP.O = false;
                        }
                        
                        object = BaritoneBlockHelper.a();
                        if (callSite == null) break block23;
                    
                        {
                            if (!object) break block24;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        BaritoneBlockHelper.d(objectArray);
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l3;
                    objectArray[0] = false;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-202579012871139500L, (long)l4);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)-20976151380742699L, (long)l4)), "HoleTP lagged back", GuiIcon.WARNING, YellowRedMode.Red);
                ClientComponent145.a(objectArray);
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
    private boolean b(Object[] var1_1) {
        block141: {
            block144: {
                block145: {
                    block142: {
                        block143: {
                            block136: {
                                block137: {
                                    block139: {
                                        block140: {
                                            block138: {
                                                block134: {
                                                    block135: {
                                                        block131: {
                                                            block133: {
                                                                block132: {
                                                                    block130: {
                                                                        block129: {
                                                                            block151: {
                                                                                block128: {
                                                                                    block150: {
                                                                                        block127: {
                                                                                            block149: {
                                                                                                block126: {
                                                                                                    block148: {
                                                                                                        block125: {
                                                                                                            block123: {
                                                                                                                block124: {
                                                                                                                    block146: {
                                                                                                                        block147: {
                                                                                                                            block122: {
                                                                                                                                var6_2 = (Integer)var1_1[0];
                                                                                                                                var5_3 = (Integer)var1_1[1];
                                                                                                                                var3_4 = (Long)var1_1[2];
                                                                                                                                var2_5 = (Integer)var1_1[3];
                                                                                                                                var7_6 = (var3_4 = HoleTP.R ^ var3_4) ^ 12013726988162L;
                                                                                                                                var9_7 = ZkmStringPool.a("r", (long)-361437313844800245L, (long)var3_4);
                                                                                                                                
                                                                                                                                v0 = new Object[3];
                                                                                                                                v0[2] = var2_5;
                                                                                                                                v0[1] = var5_3;
                                                                                                                                v0[0] = var6_2;
                                                                                                                                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v0, (long)-461861478769854784L, (long)var3_4);
                                                                                                                                if (var9_7 == null) return (boolean)v1 /* !! */ ;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (v1 /* !! */  == false) break block122;
                                                                                                                                    v7 = new Object[3];
                                                                                                                                    v7[2] = var2_5;
                                                                                                                                    v7[1] = var5_3 + 1;
                                                                                                                                    v7[0] = var6_2;
                                                                                                                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-461861478769854784L, (long)var3_4) == false) break block122;
                                                                                                                                }
                                                                                                                                v8 = new Object[3];
                                                                                                                                v8[2] = var2_5;
                                                                                                                                v8[1] = var5_3 + 2;
                                                                                                                                v8[0] = var6_2;
                                                                                                                                v9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-461861478769854784L, (long)var3_4);
                                                                                                                                v10 = var9_7;
                                                                                                                                if (var3_4 < 0L) ** GOTO lbl60
                                                                                                                                if (v10 == null) break block146;
                                                                                                                                if (v9 != false) break block147;
                                                                                                                            }
                                                                                                                            v1 /* !! */  = (CallSite)false;
                                                                                                                            return (boolean)v1 /* !! */ ;
                                                                                                                        }
                                                                                                                        v11 = new Object[4];
                                                                                                                        v11[3] = var2_5;
                                                                                                                        v11[2] = var7_6;
                                                                                                                        v11[1] = var5_3 - 1;
                                                                                                                        v11[0] = var6_2;
                                                                                                                        v9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-401831649144952965L, (long)var3_4);
                                                                                                                    }
                                                                                                                    
                                                                                                                    v10 = var9_7;
lbl60:
                                                                                                                    // 2 sources

                                                                                                                    if (v10 == null) break block123;
                                                                                                                
                                                                                                                    {
                                                                                                                        if (v9 != false) break block124;
                                                                                                                        return false;
                                                                                                                    }
                                                                                                                }
                                                                                                                v14 = new Object[4];
                                                                                                                v14[3] = var2_5 - 1;
                                                                                                                v14[2] = var7_6;
                                                                                                                v14[1] = var5_3;
                                                                                                                v14[0] = var6_2;
                                                                                                                v9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-401831649144952965L, (long)var3_4);
                                                                                                            }
                                                                                                            var10_8 = v9;
                                                                                                            v15 = new Object[4];
                                                                                                            v15[3] = var2_5 + 1;
                                                                                                            v15[2] = var7_6;
                                                                                                            v15[1] = var5_3;
                                                                                                            v15[0] = var6_2;
                                                                                                            var11_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-401831649144952965L, (long)var3_4);
                                                                                                            v16 = new Object[4];
                                                                                                            v16[3] = var2_5;
                                                                                                            v16[2] = var7_6;
                                                                                                            v16[1] = var5_3;
                                                                                                            v16[0] = var6_2 - 1;
                                                                                                            var12_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-401831649144952965L, (long)var3_4);
                                                                                                            v17 = new Object[4];
                                                                                                            v17[3] = var2_5;
                                                                                                            v17[2] = var7_6;
                                                                                                            v17[1] = var5_3;
                                                                                                            v17[0] = var6_2 + 1;
                                                                                                            var13_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-401831649144952965L, (long)var3_4);
                                                                                                            
                                                                                                            if (var10_8 == false) break block125;
                                                                                                        
                                                                                                            v19 = 1;
                                                                                                            break block148;
                                                                                                        }
                                                                                                        v19 = 0;
                                                                                                    }
                                                                                                    
                                                                                                    if (var11_9 == false) break block126;
                                                                                                
                                                                                                    v21 = 1;
                                                                                                    break block149;
                                                                                                }
                                                                                                v21 = 0;
                                                                                            }
                                                                                            
                                                                                            v22 = v19 + v21;
                                                                                            if (var12_10 == false) break block127;
                                                                                        
                                                                                            v24 = 1;
                                                                                            break block150;
                                                                                        }
                                                                                        v24 = 0;
                                                                                    }
                                                                                    
                                                                                    v25 = v22 + v24;
                                                                                    if (var13_11 == false) break block128;
                                                                                
                                                                                    v27 = 1;
                                                                                    break block151;
                                                                                }
                                                                                v27 = 0;
                                                                            }
                                                                            var14_12 = v25 + v27;
                                                                            
                                                                            v28 = var14_12;
                                                                            v29 = 4;
                                                                        
                                                                            {
                                                                                if (v28 != v29) break block129;
                                                                                return true;
                                                                            }
                                                                        }
                                                                        
                                                                        v32 = var14_12;
                                                                        v33 = 3;
                                                                    
                                                                        if (v32 != v33) return false;
                                                                        var15_13 /* !! */  = var6_2;
                                                                        var16_14 = var2_5;
                                                                        
                                                                        v35 /* !! */  = var10_8;
                                                                        v36 = var9_7;
                                                                        if (var3_4 < 0L) ** GOTO lbl187
                                                                        if (v36 == null) break block130;
                                                                        if (v35 /* !! */  == false) {
                                                                        }
                                                                        ** GOTO lbl180
                                                                    
                                                                        var16_14 = var2_5 - 1;
                                                                        
                                                                        if (var3_4 >= 0L) {
                                                                            // empty if block
                                                                        }
                                                                        break block131;
lbl180:
                                                                        // 1 sources

                                                                        v35 /* !! */  = var11_9;
                                                                    
                                                                    }
                                                                    
                                                                    v36 = var9_7;
lbl187:
                                                                    // 2 sources

                                                                    if (var3_4 < 0L) ** GOTO lbl206
                                                                    if (v36 == null) break block132;
                                                                    if (v35 /* !! */  == false) {
                                                                    }
                                                                    ** GOTO lbl199
                                                                
                                                                    var16_14 = var2_5 + 1;
                                                                    
                                                                    if (var3_4 > 0L) {
                                                                        // empty if block
                                                                    }
                                                                    break block131;
lbl199:
                                                                    // 1 sources

                                                                    v35 /* !! */  = var12_10;
                                                                
                                                                }
                                                                
                                                                v36 = var9_7;
lbl206:
                                                                // 2 sources

                                                                if (v36 == null) break block133;
                                                                if (v35 /* !! */  == false) {
                                                                }
                                                                ** GOTO lbl217
                                                            
                                                                var15_13 /* !! */  = var6_2 - 1;
                                                                
                                                                if (var3_4 >= 0L) {
                                                                    // empty if block
                                                                }
                                                                break block131;
lbl217:
                                                                // 1 sources

                                                                v35 /* !! */  = (CallSite)(var6_2 + 1);
                                                            
                                                            }
                                                            var15_13 /* !! */  = (int)v35 /* !! */ ;
                                                        }
                                                        
                                                        v43 = new Object[3];
                                                        v43[2] = var16_14;
                                                        v43[1] = var5_3;
                                                        v43[0] = var15_13 /* !! */ ;
                                                        v44 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v43, (long)-461861478769854784L, (long)var3_4);
                                                    
                                                        {
                                                            if (v44 == false) return false;
                                                            v50 = new Object[3];
                                                            v50[2] = var16_14;
                                                            v50[1] = var5_3 + 1;
                                                            v50[0] = var15_13 /* !! */ ;
                                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v50, (long)-461861478769854784L, (long)var3_4) == false) return false;
                                                        }
                                                        v51 = new Object[3];
                                                        v51[2] = var16_14;
                                                        v51[1] = var5_3 + 2;
                                                        v51[0] = var15_13 /* !! */ ;
                                                        v52 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v51, (long)-461861478769854784L, (long)var3_4);
                                                        v53 = var9_7;
                                                        if (var3_4 <= 0L) ** GOTO lbl270
                                                        if (v53 != null) {
                                                            if (v52 /* !! */  == false) {
                                                                return false;
                                                            }
                                                            v54 = new Object[4];
                                                            v54[3] = var16_14;
                                                            v54[2] = var7_6;
                                                            v54[1] = var5_3 - 1;
                                                            v54[0] = var15_13 /* !! */ ;
                                                            v52 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v54, (long)-401831649144952965L, (long)var3_4);
                                                        }
                                                        
                                                        v53 = var9_7;
lbl270:
                                                        // 2 sources

                                                        if (var3_4 > 0L) {
                                                            if (v53 == null) break block134;
                                                        }
                                                        ** GOTO lbl286
                                                    
                                                        {
                                                            if (v52 /* !! */  != false) break block135;
                                                            return false;
                                                        }
                                                    }
                                                    v52 /* !! */  = (CallSite)var15_13 /* !! */ ;
                                                }
                                                
                                                v53 = var9_7;
lbl286:
                                                // 2 sources

                                                if (var3_4 > 0L) {
                                                    if (v53 == null) break block136;
                                                }
                                                ** GOTO lbl367
                                            
                                                {
                                                    if (v52 /* !! */  == var6_2) break block137;
                                                    v61 = new Object[4];
                                                    v61[3] = var16_14;
                                                    v61[2] = var7_6;
                                                    v61[1] = var5_3;
                                                    v61[0] = var15_13 /* !! */  + (var15_13 /* !! */  - var6_2);
                                                    v52 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v61, (long)-401831649144952965L, (long)var3_4);
                                                    v62 = var9_7;
                                                    if (var3_4 < 0L) ** GOTO lbl324
                                                    if (v62 == null) break block138;
                                                }
                                                if (v52 /* !! */  == false) {
                                                    return false;
                                                }
                                                v63 = new Object[4];
                                                v63[3] = var16_14 - 1;
                                                v63[2] = var7_6;
                                                v63[1] = var5_3;
                                                v63[0] = var15_13 /* !! */ ;
                                                v52 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v63, (long)-401831649144952965L, (long)var3_4);
                                            }
                                            
                                            v62 = var9_7;
lbl324:
                                            // 2 sources

                                            if (var3_4 > 0L) {
                                                if (v62 == null) break block139;
                                            }
                                            ** GOTO lbl346
                                        
                                            {
                                                if (v52 /* !! */  != false) break block140;
                                                return false;
                                            }
                                        }
                                        v66 = new Object[4];
                                        v66[3] = var16_14 + 1;
                                        v66[2] = var7_6;
                                        v66[1] = var5_3;
                                        v66[0] = var15_13 /* !! */ ;
                                        v52 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v66, (long)-401831649144952965L, (long)var3_4);
                                    }
                                    
                                    v62 = var9_7;
lbl346:
                                    // 2 sources

                                    if (v62 == null) return (boolean)v52 /* !! */ ;
                                
                                    {
                                        if (v52 /* !! */  == false) {
                                            return false;
                                        }
                                        break block141;
                                    }
                                }
                                v69 = new Object[4];
                                v69[3] = var16_14 + (var16_14 - var2_5);
                                v69[2] = var7_6;
                                v69[1] = var5_3;
                                v69[0] = var15_13 /* !! */ ;
                                v52 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v69, (long)-401831649144952965L, (long)var3_4);
                            }
                            
                            v53 = var9_7;
lbl367:
                            // 2 sources

                            if (var3_4 >= 0L) {
                                if (v53 == null) break block142;
                            }
                            ** GOTO lbl389
                        
                            {
                                if (v52 /* !! */  != false) break block143;
                                return false;
                            }
                        }
                        v72 = new Object[4];
                        v72[3] = var16_14;
                        v72[2] = var7_6;
                        v72[1] = var5_3;
                        v72[0] = var15_13 /* !! */  - 1;
                        v52 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v72, (long)-401831649144952965L, (long)var3_4);
                    }
                    
                    v53 = var9_7;
lbl389:
                    // 2 sources

                    if (var3_4 > 0L) {
                        if (v53 == null) break block144;
                    }
                    ** GOTO lbl411
                
                    {
                        if (v52 /* !! */  != false) break block145;
                        return false;
                    }
                }
                v75 = new Object[4];
                v75[3] = var16_14;
                v75[2] = var7_6;
                v75[1] = var5_3;
                v75[0] = var15_13 /* !! */  + 1;
                v52 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v75, (long)-401831649144952965L, (long)var3_4);
            }
            
            v53 = var9_7;
lbl411:
            // 2 sources

            if (v53 == null) return (boolean)v52 /* !! */ ;
        
            {
                if (v52 /* !! */  != false) break block141;
                return false;
            }
        }
        v52 /* !! */  = (CallSite)true;
        return (boolean)v52 /* !! */ ;
    }

    /*
     * Exception decompiling
     */
    private boolean c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    private boolean d(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        this.K.set(n, n2, n3);
        return HoleTP.l.level.getBlockState((BlockPos)this.K).isAir();
    }

    static {
        R = 6865410678718L;
        U = new HashMap(13);
        x = new HoleTP();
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

