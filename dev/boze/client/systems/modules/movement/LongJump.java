/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.phys.Vec3;

public class LongJump
extends Module {
    public static final LongJump x;
    private final SliderOption y;
    private LongState16 z;
    private boolean A;
    private int B;
    private double C;
    private int D;
    private double E;
    private static final long F;
    private static final Map I;

    public LongJump() {
        long l = F ^ 0x7AFA2C5E6276L;
        long l2 = l ^ 0x44A49FF43742L;
        super("LongJump", "Jump further", HudGraphMode.Movement, l2);
        this.y = new SliderOption("Speed", 1.0, 1.0, 3.0, 0.1, "Speed");
        this.z = new LongState16();
        this.B = 0;
    }

    @EventHandler
    private void a(ModuleState20 moduleState20) {
        double d = LongJump.l.player.getX() - LongJump.l.player.xo;
        double d2 = LongJump.l.player.getZ() - LongJump.l.player.zo;
        this.C = Math.sqrt(d * d + d2 * d2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 var1_1) {
        block150: {
            block149: {
                block148: {
                    block135: {
                        block147: {
                            block143: {
                                block145: {
                                    block152: {
                                        block146: {
                                            block151: {
                                                block144: {
                                                    block142: {
                                                        block140: {
                                                            block141: {
                                                                block139: {
                                                                    block138: {
                                                                        block137: {
                                                                            block136: {
                                                                                v0 = var2_2 = LongJump.F ^ 59977514677149L;
                                                                                var4_3 = v0 ^ 121838247056688L;
                                                                                var6_4 = v0 ^ 21539756548962L;
                                                                                var8_5 = v0 ^ 106403133534464L;
                                                                                var10_6 = ZkmStringPool.a("r", (long)6992963658451717883L, (long)var2_2);
                                                                                try {
                                                                                    if (!this.A) break block135;
                                                                                }
                                                                                catch (IllegalArgumentException v1) {
                                                                                    throw ZkmStringPool.a("r", (Object)v1, (long)7039741342267140893L, (long)var2_2);
                                                                                }
                                                                                var11_7 = var1_1.e.x;
                                                                                var13_8 = var1_1.e.y;
                                                                                var15_9 = var1_1.e.z;
                                                                                try {
                                                                                    v2 = LongJump.l.player.onGround();
                                                                                    if (!v2) break block136;
                                                                                    ** GOTO lbl22
                                                                                }
                                                                                catch (IllegalArgumentException v3) {
                                                                                    try {
                                                                                        throw ZkmStringPool.a("r", (Object)v3, (long)7039741342267140893L, (long)var2_2);
lbl22:
                                                                                        // 1 sources

                                                                                        this.z.a(new Object[0]);
                                                                                    }
                                                                                    catch (IllegalArgumentException v4) {
                                                                                        throw ZkmStringPool.a("r", (Object)v4, (long)7039741342267140893L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                            }
                                                                            v5 = new Object[3];
                                                                            v5[2] = 3;
                                                                            v5[1] = LongJump.l.player.getY() - (double)((int)LongJump.l.player.getY());
                                                                            v5[0] = var4_3;
                                                                            try {
                                                                                try {
                                                                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)7004540120750457727L, (long)var2_2) != 0.41) break block137;
                                                                                }
                                                                                catch (IllegalArgumentException v6) {
                                                                                    throw ZkmStringPool.a("r", (Object)v6, (long)7039741342267140893L, (long)var2_2);
                                                                                }
                                                                                LongJump.l.player.setDeltaMovement(LongJump.l.player.getDeltaMovement().x(), 0.0, LongJump.l.player.getDeltaMovement().z());
                                                                            }
                                                                            catch (IllegalArgumentException v7) {
                                                                                throw ZkmStringPool.a("r", (Object)v7, (long)7039741342267140893L, (long)var2_2);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (LongJump.l.player.xxa != 0.0f) break block138;
                                                                            }
                                                                            catch (IllegalArgumentException v8) {
                                                                                throw ZkmStringPool.a("r", (Object)v8, (long)7039741342267140893L, (long)var2_2);
                                                                            }
                                                                            cfr_temp_0 = LongJump.l.player.zza - 0.0f;
                                                                            v9 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                            ** GOTO lbl56
                                                                        }
                                                                        catch (IllegalArgumentException v10) {
                                                                            throw ZkmStringPool.a("r", (Object)v10, (long)7039741342267140893L, (long)var2_2);
lbl56:
                                                                            // 1 sources

                                                                            try {
                                                                                if (v9 != false) break block138;
                                                                                ** GOTO lbl62
                                                                            }
                                                                            catch (IllegalArgumentException v11) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v11, (long)7039741342267140893L, (long)var2_2);
lbl62:
                                                                                    // 1 sources

                                                                                    this.D = 1;
                                                                                }
                                                                                catch (IllegalArgumentException v12) {
                                                                                    throw ZkmStringPool.a("r", (Object)v12, (long)7039741342267140893L, (long)var2_2);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    v13 = new Object[3];
                                                                    v13[2] = 3;
                                                                    v13[1] = LongJump.l.player.getY() - (double)((int)LongJump.l.player.getY());
                                                                    v13[0] = var4_3;
                                                                    try {
                                                                        try {
                                                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)7004540120750457727L, (long)var2_2) != 0.943) break block139;
                                                                        }
                                                                        catch (IllegalArgumentException v14) {
                                                                            throw ZkmStringPool.a("r", (Object)v14, (long)7039741342267140893L, (long)var2_2);
                                                                        }
                                                                        LongJump.l.player.setDeltaMovement(LongJump.l.player.getDeltaMovement().x(), 0.0, LongJump.l.player.getDeltaMovement().z());
                                                                    }
                                                                    catch (IllegalArgumentException v15) {
                                                                        throw ZkmStringPool.a("r", (Object)v15, (long)7039741342267140893L, (long)var2_2);
                                                                    }
                                                                }
                                                                try {
                                                                    if (this.D != 1) ** GOTO lbl125
                                                                    ** GOTO lbl90
                                                                }
                                                                catch (IllegalArgumentException v16) {
                                                                    throw ZkmStringPool.a("r", (Object)v16, (long)7039741342267140893L, (long)var2_2);
lbl90:
                                                                    // 1 sources

                                                                    try {
                                                                        cfr_temp_1 = LongJump.l.player.zza - 0.0f;
                                                                        v17 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                                        ** GOTO lbl97
                                                                    }
                                                                    catch (IllegalArgumentException v18) {
                                                                        throw ZkmStringPool.a("r", (Object)v18, (long)7039741342267140893L, (long)var2_2);
lbl97:
                                                                        // 1 sources

                                                                        try {
                                                                            if (v17 != false) ** GOTO lbl116
                                                                            ** GOTO lbl103
                                                                        }
                                                                        catch (IllegalArgumentException v19) {
                                                                            throw ZkmStringPool.a("r", (Object)v19, (long)7039741342267140893L, (long)var2_2);
lbl103:
                                                                            // 1 sources

                                                                            try {
                                                                                v20 = LongJump.l.player.xxa;
                                                                                ** GOTO lbl109
                                                                            }
                                                                            catch (IllegalArgumentException v21) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v21, (long)7039741342267140893L, (long)var2_2);
lbl109:
                                                                                    // 1 sources

                                                                                    cfr_temp_2 = v20 - 0.0f;
                                                                                    v22 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                                                                }
                                                                                catch (IllegalArgumentException v23) {
                                                                                    throw ZkmStringPool.a("r", (Object)v23, (long)7039741342267140893L, (long)var2_2);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                try {
                                                                    if (v22 == false) break block140;
lbl116:
                                                                    // 2 sources

                                                                    this.D = 2;
                                                                    v24 = new Object[1];
                                                                    v24[0] = var6_4;
                                                                    this.E = ClientComponent94.a(v24) - 0.01;
                                                                    break block140;
                                                                }
                                                                catch (IllegalArgumentException v25) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v25, (long)7039741342267140893L, (long)var2_2);
lbl125:
                                                                        // 1 sources

                                                                        v26 = this.D;
                                                                        v27 = 2;
                                                                    }
                                                                    catch (IllegalArgumentException v28) {
                                                                        throw ZkmStringPool.a("r", (Object)v28, (long)7039741342267140893L, (long)var2_2);
                                                                    }
                                                                }
                                                                try {
                                                                    if (v26 == v27) {
                                                                    }
                                                                    ** GOTO lbl142
                                                                }
                                                                catch (IllegalArgumentException v29) {
                                                                    throw ZkmStringPool.a("r", (Object)v29, (long)7039741342267140893L, (long)var2_2);
                                                                }
                                                                this.D = 3;
                                                                LongJump.l.player.setDeltaMovement(LongJump.l.player.getDeltaMovement().x(), 0.424, LongJump.l.player.getDeltaMovement().z());
                                                                var13_8 = 0.424;
                                                                try {
                                                                    this.E *= 2.149802 * this.y.a(new Object[0]);
                                                                    break block140;
lbl142:
                                                                    // 1 sources

                                                                    v30 = this.D;
                                                                    ** GOTO lbl147
                                                                }
                                                                catch (IllegalArgumentException v31) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v31, (long)7039741342267140893L, (long)var2_2);
lbl147:
                                                                        // 1 sources

                                                                        v32 = 3;
                                                                    }
                                                                    catch (IllegalArgumentException v33) {
                                                                        throw ZkmStringPool.a("r", (Object)v33, (long)7039741342267140893L, (long)var2_2);
                                                                    }
                                                                }
                                                                if (v30 != v32) ** GOTO lbl160
                                                                this.D = 4;
                                                                v34 = new Object[1];
                                                                v34[0] = var6_4;
                                                                var17_10 = 0.66 * (this.C - ClientComponent94.a(v34));
                                                                try {
                                                                    this.E = this.C - var17_10;
                                                                    break block140;
lbl160:
                                                                    // 1 sources

                                                                    v35 = LongJump.l.level.noCollision(LongJump.l.player.getBoundingBox().move(0.0, LongJump.l.player.getDeltaMovement().y, 0.0));
                                                                }
                                                                catch (IllegalArgumentException v36) {
                                                                    throw ZkmStringPool.a("r", (Object)v36, (long)7039741342267140893L, (long)var2_2);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (v35) {
                                                                        }
                                                                        ** GOTO lbl177
                                                                    }
                                                                    catch (IllegalArgumentException v37) {
                                                                        throw ZkmStringPool.a("r", (Object)v37, (long)7039741342267140893L, (long)var2_2);
                                                                    }
                                                                    v38 = LongJump.l.player.verticalCollision;
                                                                }
                                                                catch (IllegalArgumentException v39) {
                                                                    throw ZkmStringPool.a("r", (Object)v39, (long)7039741342267140893L, (long)var2_2);
                                                                }
                                                                try {
                                                                    if (!v38) break block141;
lbl177:
                                                                    // 2 sources

                                                                    this.D = 1;
                                                                }
                                                                catch (IllegalArgumentException v40) {
                                                                    throw ZkmStringPool.a("r", (Object)v40, (long)7039741342267140893L, (long)var2_2);
                                                                }
                                                            }
                                                            this.E = this.C - this.C / 159.0;
                                                        }
                                                        v41 = new Object[1];
                                                        v41[0] = var6_4;
                                                        this.E = Math.max(this.E, ClientComponent94.a(v41));
                                                        var17_11 = LongJump.l.player.input.getMoveVector().y;
                                                        var18_12 = LongJump.l.player.input.getMoveVector().x;
                                                        var19_13 = LongJump.l.player.getYRot();
                                                        try {
                                                            try {
                                                                if (var17_11 == 0.0f) break block142;
                                                            }
                                                            catch (IllegalArgumentException v42) {
                                                                throw ZkmStringPool.a("r", (Object)v42, (long)7039741342267140893L, (long)var2_2);
                                                            }
                                                            cfr_temp_3 = var18_12 - 0.0f;
                                                            v43 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
                                                            ** GOTO lbl203
                                                        }
                                                        catch (IllegalArgumentException v44) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v44, (long)7039741342267140893L, (long)var2_2);
lbl203:
                                                                // 1 sources

                                                                if (v43 == false) {
                                                                }
                                                                ** GOTO lbl213
                                                            }
                                                            catch (IllegalArgumentException v45) {
                                                                throw ZkmStringPool.a("r", (Object)v45, (long)7039741342267140893L, (long)var2_2);
                                                            }
                                                        }
                                                    }
                                                    var11_7 = 0.0;
                                                    var15_9 = 0.0;
                                                    try {
                                                        break block143;
lbl213:
                                                        // 1 sources

                                                        cfr_temp_4 = var18_12 - 1.0f;
                                                        v46 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1);
                                                    }
                                                    catch (IllegalArgumentException v47) {
                                                        throw ZkmStringPool.a("r", (Object)v47, (long)7039741342267140893L, (long)var2_2);
                                                    }
                                                    try {
                                                        try {
                                                            if (v46 >= 0) {
                                                            }
                                                            ** GOTO lbl245
                                                        }
                                                        catch (IllegalArgumentException v48) {
                                                            throw ZkmStringPool.a("r", (Object)v48, (long)7039741342267140893L, (long)var2_2);
                                                        }
                                                        v49 = var19_13;
                                                        cfr_temp_5 = var17_11 - 0.0f;
                                                        v50 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 > 0.0f ? 1 : -1);
                                                        ** GOTO lbl232
                                                    }
                                                    catch (IllegalArgumentException v51) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v51, (long)7039741342267140893L, (long)var2_2);
lbl232:
                                                            // 1 sources

                                                            if (v50 <= 0) break block144;
                                                        }
                                                        catch (IllegalArgumentException v52) {
                                                            throw ZkmStringPool.a("r", (Object)v52, (long)7039741342267140893L, (long)var2_2);
                                                        }
                                                    }
                                                    v53 = -45;
                                                    break block151;
                                                }
                                                v53 = 45;
                                            }
                                            var19_13 = v49 + (float)v53;
                                            var18_12 = 0.0f;
                                            try {
                                                break block145;
lbl245:
                                                // 1 sources

                                                cfr_temp_6 = var18_12 - -1.0f;
                                                v54 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
                                            }
                                            catch (IllegalArgumentException v55) {
                                                throw ZkmStringPool.a("r", (Object)v55, (long)7039741342267140893L, (long)var2_2);
                                            }
                                            try {
                                                try {
                                                    if (v54 > 0) break block145;
                                                }
                                                catch (IllegalArgumentException v56) {
                                                    throw ZkmStringPool.a("r", (Object)v56, (long)7039741342267140893L, (long)var2_2);
                                                }
                                                v57 = var19_13;
                                                cfr_temp_7 = var17_11 - 0.0f;
                                                v58 = cfr_temp_7 == 0.0f ? 0 : (cfr_temp_7 > 0.0f ? 1 : -1);
                                                ** GOTO lbl263
                                            }
                                            catch (IllegalArgumentException v59) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v59, (long)7039741342267140893L, (long)var2_2);
lbl263:
                                                    // 1 sources

                                                    if (v58 <= 0) break block146;
                                                }
                                                catch (IllegalArgumentException v60) {
                                                    throw ZkmStringPool.a("r", (Object)v60, (long)7039741342267140893L, (long)var2_2);
                                                }
                                            }
                                            v61 = 45;
                                            break block152;
                                        }
                                        v61 = -45;
                                    }
                                    var19_13 = v57 + (float)v61;
                                    var18_12 = 0.0f;
                                }
                                try {
                                    if (var17_11 > 0.0f) {
                                    }
                                    ** GOTO lbl284
                                }
                                catch (IllegalArgumentException v62) {
                                    throw ZkmStringPool.a("r", (Object)v62, (long)7039741342267140893L, (long)var2_2);
                                }
                                var17_11 = 1.0f;
                                try {
                                    break block143;
lbl284:
                                    // 1 sources

                                    v63 = var17_11;
                                    v64 = 0.0f;
                                    ** GOTO lbl290
                                }
                                catch (IllegalArgumentException v65) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v65, (long)7039741342267140893L, (long)var2_2);
lbl290:
                                        // 1 sources

                                        cfr_temp_8 = v63 - v64;
                                        v66 = cfr_temp_8 == 0.0f ? 0 : (cfr_temp_8 < 0.0f ? -1 : 1);
                                    }
                                    catch (IllegalArgumentException v67) {
                                        throw ZkmStringPool.a("r", (Object)v67, (long)7039741342267140893L, (long)var2_2);
                                    }
                                }
                                if (v66 < 0) {
                                    var17_11 = -1.0f;
                                }
                            }
                            var20_14 = Math.cos(Math.toRadians(var19_13 + 90.0f));
                            var22_15 = Math.sin(Math.toRadians(var19_13 + 90.0f));
                            try {
                                if (var17_11 != 0.0f) break block147;
                                ** GOTO lbl306
                            }
                            catch (IllegalArgumentException v68) {
                                throw ZkmStringPool.a("r", (Object)v68, (long)7039741342267140893L, (long)var2_2);
lbl306:
                                // 1 sources

                                try {
                                    v69 = var18_12;
                                    ** GOTO lbl312
                                }
                                catch (IllegalArgumentException v70) {
                                    throw ZkmStringPool.a("r", (Object)v70, (long)7039741342267140893L, (long)var2_2);
lbl312:
                                    // 1 sources

                                    try {
                                        if (v69 != 0.0f) break block147;
                                        ** GOTO lbl318
                                    }
                                    catch (IllegalArgumentException v71) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v71, (long)7039741342267140893L, (long)var2_2);
lbl318:
                                            // 1 sources

                                            var1_1.e = new Vec3(0.0, var13_8, 0.0);
                                            break block135;
                                        }
                                        catch (IllegalArgumentException v72) {
                                            throw ZkmStringPool.a("r", (Object)v72, (long)7039741342267140893L, (long)var2_2);
                                        }
                                    }
                                }
                            }
                        }
                        var11_7 = (double)var17_11 * this.E * var20_14 + (double)var18_12 * this.E * var22_15;
                        var15_9 = (double)var17_11 * this.E * var22_15 - (double)var18_12 * this.E * var20_14;
                        var1_1.e = new Vec3(var11_7, var13_8, var15_9);
                    }
                    try {
                        try {
                            if (LongJump.l.player.onGround()) {
                            }
                            ** GOTO lbl339
                        }
                        catch (IllegalArgumentException v73) {
                            throw ZkmStringPool.a("r", (Object)v73, (long)7039741342267140893L, (long)var2_2);
                        }
                        ++this.B;
                        break block148;
                    }
                    catch (IllegalArgumentException v74) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v74, (long)7039741342267140893L, (long)var2_2);
lbl339:
                            // 1 sources

                            v75 = LongJump.l.player.onGround();
                        }
                        catch (IllegalArgumentException v76) {
                            throw ZkmStringPool.a("r", (Object)v76, (long)7039741342267140893L, (long)var2_2);
                        }
                    }
                    try {
                        try {
                            if (v75) break block148;
                        }
                        catch (IllegalArgumentException v77) {
                            throw ZkmStringPool.a("r", (Object)v77, (long)7039741342267140893L, (long)var2_2);
                        }
                        v78 = this.B--;
                        ** GOTO lbl360
                    }
                    catch (IllegalArgumentException v79) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v79, (long)7039741342267140893L, (long)var2_2);
                        }
                        catch (IllegalArgumentException v80) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v80, (long)7039741342267140893L, (long)var2_2);
                            }
                            catch (IllegalArgumentException v81) {
                                throw ZkmStringPool.a("r", (Object)v81, (long)7039741342267140893L, (long)var2_2);
                            }
                        }
lbl360:
                        // 2 sources

                        if (v78 != 0) {
                            // empty if block
                        }
                    }
                }
                v82 = new Object[2];
                v82[1] = 480.0;
                v82[0] = var8_5;
                try {
                    try {
                        if (!this.z.a(v82)) break block149;
                    }
                    catch (IllegalArgumentException v83) {
                        throw ZkmStringPool.a("r", (Object)v83, (long)7039741342267140893L, (long)var2_2);
                    }
                    LongJump.l.player.setDeltaMovement(0.0, LongJump.l.player.getDeltaMovement().y(), 0.0);
                    this.A = false;
                }
                catch (IllegalArgumentException v84) {
                    throw ZkmStringPool.a("r", (Object)v84, (long)7039741342267140893L, (long)var2_2);
                }
            }
            try {
                v85 = new Object[2];
                v85[1] = 780.0;
                v85[0] = var8_5;
                v86 = this.z.a(v85);
            }
            catch (IllegalArgumentException v87) {
                throw ZkmStringPool.a("r", (Object)v87, (long)7039741342267140893L, (long)var2_2);
            }
            try {
                if (!v86) break block150;
                LongJump.l.player.setDeltaMovement(0.0, LongJump.l.player.getDeltaMovement().y(), 0.0);
                this.A = true;
                v88 = this.z;
            }
            catch (IllegalArgumentException v89) {
                throw ZkmStringPool.a("r", (Object)v89, (long)7039741342267140893L, (long)var2_2);
            }
            v88.a(new Object[0]);
        }
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        int n = (Integer)objectArray[2];
        l = F ^ l;
        try {
            if (n < 0) {
                throw new IllegalArgumentException();
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6951877932692859605L, (long)l);
        }
        BigDecimal bigDecimal = new BigDecimal(d);
        bigDecimal = bigDecimal.setScale(n, RoundingMode.HALF_UP);
        return bigDecimal.doubleValue();
    }

    static {
        F = 80925254849784L;
        I = new HashMap(13);
        x = new LongJump();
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

