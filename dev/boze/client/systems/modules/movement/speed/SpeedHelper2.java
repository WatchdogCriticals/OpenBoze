/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.decoration.ArmorStand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.block.WebBlock
 */
package dev.boze.client.systems.modules.movement.speed;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SemiFullMode2;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent64;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.BooleanState3;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.WebBlock;

public class SpeedHelper2
extends ClientComponent64 {
    private float b;
    private float c;
    private float d;
    private boolean e = true;
    private float f = -420.0f;
    private static final Map i = new HashMap(13);

    public SpeedHelper2(Speed speed) {
        super(speed);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = true;
        this.f = -420.0f;
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x3EF1CED5EA3BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l2;
        ModuleHelper5.b(objectArray2);
    }

    @Override
    public void c(Object[] objectArray) {
        ModuleState17 moduleState17 = (ModuleState17)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void d(Object[] var1_1) {
        block37: {
            block39: {
                block36: {
                    block30: {
                        block31: {
                            var3_2 = (Long)var1_1[0];
                            var2_3 = (ModuleState20)var1_1[1];
                            var5_4 = var3_2 ^ 55322727138444L;
                            var7_5 = ZkmStringPool.a("r", (long)8323387219902984600L, (long)var3_2);
                            try {
                                cfr_temp_0 = this.a.S.a(new Object[0]) - 0.0;
                                v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                if (var7_5 != null) break block30;
                                if (v0 <= 0) break block31;
                            }
                            catch (ArrayIndexOutOfBoundsException v1) {
                                throw ZkmStringPool.a("r", (Object)v1, (long)8313016064156278645L, (long)var3_2);
                            }
                            for (Entity var9_8 : SpeedHelper2.l.level.entitiesForRendering()) {
                                block35: {
                                    block34: {
                                        block33: {
                                            block32: {
                                                v2 = var9_8;
                                                v3 = var7_5;
                                                if (var3_2 < 0L) ** GOTO lbl34
                                                if (v3 != null) break block32;
                                                {
                                                    catch (ArrayIndexOutOfBoundsException v4) {
                                                        throw ZkmStringPool.a("r", (Object)v4, (long)8313016064156278645L, (long)var3_2);
                                                    }
                                                }
                                                ** try [egrp 2[TRYBLOCK] [4 : 130->152)] { 
                                                {
lbl25:
                                                    // 1 sources

                                                    if (!(v2 instanceof LivingEntity)) continue;
                                                }
lbl27:
                                                // 1 sources

                                                catch (ArrayIndexOutOfBoundsException v5) {
                                                    throw ZkmStringPool.a("r", (Object)v5, (long)8313016064156278645L, (long)var3_2);
                                                }
                                                v2 = var9_8;
                                            }
                                            if (var3_2 < 0L) break block33;
                                            v3 = var7_5;
lbl34:
                                            // 2 sources

                                            if (v3 != null) break block33;
                                            {
                                                catch (ArrayIndexOutOfBoundsException v6) {
                                                    throw ZkmStringPool.a("r", (Object)v6, (long)8313016064156278645L, (long)var3_2);
                                                }
                                            }
                                            try {
                                                if (v2 == SpeedHelper2.l.player) continue;
                                                v2 = var9_8;
                                            }
                                            catch (ArrayIndexOutOfBoundsException v7) {
                                                throw ZkmStringPool.a("r", (Object)v7, (long)8313016064156278645L, (long)var3_2);
                                            }
                                        }
                                        v8 = v2 instanceof ArmorStand;
                                        v9 = var7_5;
                                        if (var3_2 < 0L) ** GOTO lbl63
                                        if (v9 != null) break block34;
                                        {
                                            catch (ArrayIndexOutOfBoundsException v10) {
                                                throw ZkmStringPool.a("r", (Object)v10, (long)8313016064156278645L, (long)var3_2);
                                            }
                                        }
                                        try {
                                            if (v8 != 0) continue;
                                            v8 = var9_8 instanceof Player;
                                        }
                                        catch (ArrayIndexOutOfBoundsException v11) {
                                            throw ZkmStringPool.a("r", (Object)v11, (long)8313016064156278645L, (long)var3_2);
                                        }
                                    }
                                    if (var3_2 < 0L) break block35;
                                    v9 = var7_5;
lbl63:
                                    // 2 sources

                                    if (v9 != null) break block35;
                                    {
                                        catch (ArrayIndexOutOfBoundsException v12) {
                                            throw ZkmStringPool.a("r", (Object)v12, (long)8313016064156278645L, (long)var3_2);
                                        }
                                    }
                                    try {
                                        if (v8 != 0) continue;
                                        cfr_temp_1 = (double)var9_8.distanceTo((Entity)SpeedHelper2.l.player) - 1.5;
                                        v8 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                    }
                                    catch (ArrayIndexOutOfBoundsException v13) {
                                        throw ZkmStringPool.a("r", (Object)v13, (long)8313016064156278645L, (long)var3_2);
                                    }
                                }
                                try {
                                    if (v8 > 0) continue;
                                    SpeedHelper2.l.player.setDeltaMovement(SpeedHelper2.l.player.getDeltaMovement().x * (1.0 + this.a.S.a(new Object[0])), SpeedHelper2.l.player.getDeltaMovement().y, SpeedHelper2.l.player.getDeltaMovement().z * (1.0 + this.a.S.a(new Object[0])));
                                    return;
                                }
                                catch (ArrayIndexOutOfBoundsException v14) {
                                    throw ZkmStringPool.a("r", (Object)v14, (long)8313016064156278645L, (long)var3_2);
                                }
                            }
                        }
                        if (var3_2 <= 0L) break block37;
                        cfr_temp_2 = this.f - -420.0f;
                        v0 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                    }
                    if (var7_5 != null) break block36;
                    {
                        catch (ArrayIndexOutOfBoundsException v15) {
                            throw ZkmStringPool.a("r", (Object)v15, (long)8313016064156278645L, (long)var3_2);
                        }
                    }
                    if (v0 == false) break block37;
                    try {
                        block40: {
                            if (var3_2 < 0L) break block39;
                            break block40;
                            catch (ArrayIndexOutOfBoundsException v16) {
                                throw ZkmStringPool.a("r", (Object)v16, (long)8313016064156278645L, (long)var3_2);
                            }
                        }
                        v0 = (double)SpeedHelper2.l.player.isShiftKeyDown();
                    }
                    catch (ArrayIndexOutOfBoundsException v17) {
                        throw ZkmStringPool.a("r", (Object)v17, (long)8313016064156278645L, (long)var3_2);
                    }
                }
                if (v0 != false) break block37;
                try {
                    SpeedHelper2.l.player.setSprinting(true);
                }
                catch (ArrayIndexOutOfBoundsException var8_7) {
                    // empty catch block
                }
            }
            v18 = new Object[2];
            v18[1] = var5_4;
            v18[0] = new BooleanState3(this.f, SpeedHelper2.l.player.getXRot());
            var2_3.c(v18);
        }
    }

    @Override
    public void e(Object[] objectArray) {
        ModuleState10 moduleState10 = (ModuleState10)objectArray[0];
    }

    @Override
    public void g(Object[] objectArray) {
        BooleanState2 booleanState2 = (BooleanState2)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void f(Object[] var1_1) {
        block86: {
            block85: {
                block82: {
                    block84: {
                        block80: {
                            block91: {
                                block81: {
                                    block90: {
                                        block79: {
                                            block78: {
                                                block75: {
                                                    block74: {
                                                        block73: {
                                                            block70: {
                                                                block72: {
                                                                    block69: {
                                                                        var3_2 = (Long)var1_1[0];
                                                                        var2_3 = (ModuleState15)var1_1[1];
                                                                        v0 = var3_2;
                                                                        var5_4 = v0 ^ 4544467034574L;
                                                                        var7_5 = v0 ^ 68704806913508L;
                                                                        var9_6 = ZkmStringPool.a("r", (long)-8117529437885035198L, (long)var3_2);
                                                                        try {
                                                                            if (!SpeedHelper2.l.player.isShiftKeyDown()) break block69;
                                                                        }
                                                                        catch (Exception v1) {
                                                                            throw ZkmStringPool.a("r", (Object)v1, (long)-8104256669742570577L, (long)var3_2);
                                                                        }
                                                                        return;
                                                                    }
                                                                    if (this.a.E.a().booleanValue()) break block70;
                                                                    {
                                                                        catch (Exception v2) {
                                                                            throw ZkmStringPool.a("r", (Object)v2, (long)-8104256669742570577L, (long)var3_2);
                                                                        }
                                                                    }
                                                                    v3 = SpeedHelper2.l.player.isInWater();
                                                                    try {
                                                                        block87: {
                                                                            if (v3) break block72;
                                                                            break block87;
                                                                            catch (Exception v4) {
                                                                                throw ZkmStringPool.a("r", (Object)v4, (long)-8104256669742570577L, (long)var3_2);
                                                                            }
                                                                        }
                                                                        v5 = SpeedHelper2.l.player.isUnderWater();
                                                                    }
                                                                    catch (Exception v6) {
                                                                        throw ZkmStringPool.a("r", (Object)v6, (long)-8104256669742570577L, (long)var3_2);
                                                                    }
                                                                    try {
                                                                        if (v5) break block72;
                                                                        v7 = SpeedHelper2.l.player.isInLava();
                                                                    }
                                                                    catch (Exception v8) {
                                                                        throw ZkmStringPool.a("r", (Object)v8, (long)-8104256669742570577L, (long)var3_2);
                                                                    }
                                                                    try {
                                                                        if (!v7) break block70;
                                                                    }
                                                                    catch (Exception v9) {
                                                                        throw ZkmStringPool.a("r", (Object)v9, (long)-8104256669742570577L, (long)var3_2);
                                                                    }
                                                                }
                                                                return;
                                                            }
                                                            if (this.a.F.a().booleanValue()) break block73;
                                                            {
                                                                catch (Exception v10) {
                                                                    throw ZkmStringPool.a("r", (Object)v10, (long)-8104256669742570577L, (long)var3_2);
                                                                }
                                                            }
                                                            ** try [egrp 7[TRYBLOCK] [19 : 245->289)] { 
                                                            {
lbl54:
                                                                // 1 sources

                                                                v11 = new Object[2];
                                                                v11[1] = WebBlock.class;
                                                                v11[0] = var7_5;
                                                                if (!ClientComponent94.o(v11)) break block73;
                                                            }
lbl60:
                                                            // 1 sources

                                                            catch (Exception v12) {
                                                                throw ZkmStringPool.a("r", (Object)v12, (long)-8104256669742570577L, (long)var3_2);
                                                            }
                                                            return;
                                                        }
                                                        v13 = new Object[1];
                                                        v13[0] = var5_4;
                                                        try {
                                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-8098959855196787135L, (long)var3_2) == false) break block74;
                                                        }
                                                        catch (Exception v14) {
                                                            throw ZkmStringPool.a("r", (Object)v14, (long)-8104256669742570577L, (long)var3_2);
                                                        }
                                                        return;
                                                    }
                                                    try {
                                                        if (var2_3.a(new Object[0])) {
                                                            this.f = -420.0f;
                                                            return;
                                                        }
                                                    }
                                                    catch (Exception v15) {
                                                        throw ZkmStringPool.a("r", (Object)v15, (long)-8104256669742570577L, (long)var3_2);
                                                    }
                                                    this.f = SpeedHelper2.l.player.getYRot();
                                                    if (this.b != 0.0f) break block75;
                                                    {
                                                        catch (Exception v16) {
                                                            throw ZkmStringPool.a("r", (Object)v16, (long)-8104256669742570577L, (long)var3_2);
                                                        }
                                                    }
                                                    cfr_temp_0 = this.c - 0.0f;
                                                    v17 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    try {
                                                        block88: {
                                                            if (v17 != false) break block75;
                                                            break block88;
                                                            catch (Exception v18) {
                                                                throw ZkmStringPool.a("r", (Object)v18, (long)-8104256669742570577L, (long)var3_2);
                                                            }
                                                        }
                                                        this.f = -420.0f;
                                                        return;
                                                    }
                                                    catch (Exception v19) {
                                                        throw ZkmStringPool.a("r", (Object)v19, (long)-8104256669742570577L, (long)var3_2);
                                                    }
                                                }
                                                if (this.b == 0.0f) ** GOTO lbl170
                                                {
                                                    catch (Exception v20) {
                                                        throw ZkmStringPool.a("r", (Object)v20, (long)-8104256669742570577L, (long)var3_2);
                                                    }
                                                }
                                                cfr_temp_1 = this.c - 1.0f;
                                                v21 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                if (v21 >= 0) {
                                                    break block78;
                                                }
                                                ** GOTO lbl138
                                                catch (Exception v22) {
                                                    throw ZkmStringPool.a("r", (Object)v22, (long)-8104256669742570577L, (long)var3_2);
                                                }
                                            }
                                            try {
                                                block89: {
                                                    break block89;
                                                    catch (Exception v23) {
                                                        throw ZkmStringPool.a("r", (Object)v23, (long)-8104256669742570577L, (long)var3_2);
                                                    }
                                                }
                                                v24 = this;
                                                v25 = v24;
                                                v26 = v24.f;
                                                if (!(this.b > 0.0f)) break block79;
                                            }
                                            catch (Exception v27) {
                                                throw ZkmStringPool.a("r", (Object)v27, (long)-8104256669742570577L, (long)var3_2);
                                            }
                                            v28 = -45;
                                            break block90;
                                        }
                                        v28 = 45;
                                    }
                                    try {
                                        v25.f = v26 + (float)v28;
                                        break block80;
lbl138:
                                        // 1 sources

                                        cfr_temp_2 = this.c - -1.0f;
                                        v29 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                    }
                                    catch (Exception v30) {
                                        throw ZkmStringPool.a("r", (Object)v30, (long)-8104256669742570577L, (long)var3_2);
                                    }
                                    if (v29 > 0) break block80;
                                    {
                                        catch (Exception v31) {
                                            throw ZkmStringPool.a("r", (Object)v31, (long)-8104256669742570577L, (long)var3_2);
                                        }
                                    }
                                    ** try [egrp 19[TRYBLOCK] [51 : 618->648)] { 
                                    {
lbl149:
                                        // 1 sources

                                        v32 = this;
                                        v33 = v32;
                                        v34 = v32.f;
                                        if (!(this.b > 0.0f)) break block81;
                                    }
lbl154:
                                    // 1 sources

                                    catch (Exception v35) {
                                        throw ZkmStringPool.a("r", (Object)v35, (long)-8104256669742570577L, (long)var3_2);
                                    }
                                    v36 = 45;
                                    break block91;
                                }
                                v36 = -45;
                            }
                            v33.f = v34 + (float)v36;
                        }
                        if (!(this.b < 0.0f)) break block82;
                        {
                            catch (Exception v37) {
                                throw ZkmStringPool.a("r", (Object)v37, (long)-8104256669742570577L, (long)var3_2);
                            }
                        }
                        try {
                            this.f += 180.0f;
                            break block82;
lbl170:
                            // 1 sources

                            cfr_temp_3 = this.c - 0.0f;
                            v38 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
                        }
                        catch (Exception v39) {
                            throw ZkmStringPool.a("r", (Object)v39, (long)-8104256669742570577L, (long)var3_2);
                        }
                        if (v38 == false) break block82;
                        {
                            catch (Exception v40) {
                                throw ZkmStringPool.a("r", (Object)v40, (long)-8104256669742570577L, (long)var3_2);
                            }
                        }
                        cfr_temp_4 = this.c - 1.0f;
                        v41 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1);
                        if (v41 >= 0) {
                            break block84;
                        }
                        ** GOTO lbl196
                        catch (Exception v42) {
                            throw ZkmStringPool.a("r", (Object)v42, (long)-8104256669742570577L, (long)var3_2);
                        }
                    }
                    try {
                        this.f += -90.0f;
                        break block82;
                        catch (Exception v43) {
                            throw ZkmStringPool.a("r", (Object)v43, (long)-8104256669742570577L, (long)var3_2);
                        }
lbl196:
                        // 1 sources

                        cfr_temp_5 = this.c - 1.0f;
                        v44 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 < 0.0f ? -1 : 1);
                    }
                    catch (Exception v45) {
                        throw ZkmStringPool.a("r", (Object)v45, (long)-8104256669742570577L, (long)var3_2);
                    }
                    try {
                        if (v44 <= 0) {
                            this.f += 90.0f;
                        }
                    }
                    catch (Exception v46) {
                        throw ZkmStringPool.a("r", (Object)v46, (long)-8104256669742570577L, (long)var3_2);
                    }
                }
                if (!(this.d > 0.0f)) break block85;
                {
                    catch (Exception v47) {
                        throw ZkmStringPool.a("r", (Object)v47, (long)-8104256669742570577L, (long)var3_2);
                    }
                }
                this.f += 45.0f;
                break block86;
            }
            try {
                block92: {
                    break block92;
                    catch (Exception v48) {
                        throw ZkmStringPool.a("r", (Object)v48, (long)-8104256669742570577L, (long)var3_2);
                    }
                }
                cfr_temp_6 = this.d - 0.0f;
                v49 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
            }
            catch (Exception v50) {
                throw ZkmStringPool.a("r", (Object)v50, (long)-8104256669742570577L, (long)var3_2);
            }
            try {
                if (v49 < 0) {
                    this.f -= 45.0f;
                }
            }
            catch (Exception v51) {
                throw ZkmStringPool.a("r", (Object)v51, (long)-8104256669742570577L, (long)var3_2);
            }
        }
        this.f %= 360.0f;
        try {
            SpeedHelper2.l.player.setSprinting(true);
        }
        catch (Exception var10_7) {
            // empty catch block
        }
        var2_3.d = this.f;
        var2_3.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] var1_1) {
        block145: {
            block146: {
                block143: {
                    block144: {
                        block141: {
                            block142: {
                                block140: {
                                    block139: {
                                        block138: {
                                            block137: {
                                                block136: {
                                                    block134: {
                                                        block135: {
                                                            block133: {
                                                                block148: {
                                                                    block131: {
                                                                        block132: {
                                                                            block147: {
                                                                                block129: {
                                                                                    block130: {
                                                                                        block128: {
                                                                                            block126: {
                                                                                                block127: {
                                                                                                    block122: {
                                                                                                        block123: {
                                                                                                            block125: {
                                                                                                                block124: {
                                                                                                                    block121: {
                                                                                                                        block120: {
                                                                                                                            var4_2 = (BooleanState)var1_1[0];
                                                                                                                            var2_3 = (Long)var1_1[1];
                                                                                                                            v0 = var2_3;
                                                                                                                            var5_4 = v0 ^ 8142337129493L;
                                                                                                                            var7_5 = v0 ^ 125948444800498L;
                                                                                                                            var9_6 = v0 ^ 67316294817855L;
                                                                                                                            var11_7 = ZkmStringPool.a("r", (long)-3277566398672580455L, (long)var2_3);
                                                                                                                            try {
                                                                                                                                v1 /* !! */  = ClientComponent34.a.a(new Object[0]);
                                                                                                                                if (var11_7 != null) break block120;
                                                                                                                                if (v1 /* !! */ ) {
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            catch (ArrayIndexOutOfBoundsException v2) {
                                                                                                                                throw ZkmStringPool.a("r", (Object)v2, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                            }
                                                                                                                            v1 /* !! */  = SpeedHelper2.l.player.isShiftKeyDown();
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            v3 = var11_7;
                                                                                                                            if (var2_3 > 0L) {
                                                                                                                                if (v3 != null) break block121;
                                                                                                                                if (v1 /* !! */ ) {
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            ** GOTO lbl34
                                                                                                                        }
                                                                                                                        catch (ArrayIndexOutOfBoundsException v4) {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v4, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                        }
                                                                                                                        v1 /* !! */  = this.a.E.a();
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        v3 = var11_7;
lbl34:
                                                                                                                        // 2 sources

                                                                                                                        if (v3 != null) break block122;
                                                                                                                    }
                                                                                                                    catch (ArrayIndexOutOfBoundsException v5) {
                                                                                                                        try {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v5, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                        }
                                                                                                                        catch (ArrayIndexOutOfBoundsException v6) {
                                                                                                                            try {
                                                                                                                                throw ZkmStringPool.a("r", (Object)v6, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                            }
                                                                                                                            catch (ArrayIndexOutOfBoundsException v7) {
                                                                                                                                try {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v7, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                                }
                                                                                                                                catch (ArrayIndexOutOfBoundsException v8) {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v8, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    {
                                                                                                                        if (v1 /* !! */ ) break block123;
                                                                                                                        v1 /* !! */  = SpeedHelper2.l.player.isInWater();
                                                                                                                        v9 = var11_7;
                                                                                                                        if (var2_3 < 0L) ** GOTO lbl57
                                                                                                                        if (v9 != null) break block124;
                                                                                                                    }
                                                                                                                    if (v1 /* !! */  != false) return;
                                                                                                                    v1 /* !! */  = SpeedHelper2.l.player.isUnderWater();
                                                                                                                }
                                                                                                                try {
                                                                                                                    v9 = var11_7;
lbl57:
                                                                                                                    // 2 sources

                                                                                                                    if (var2_3 >= 0L) {
                                                                                                                        if (v9 != null) break block125;
                                                                                                                    }
                                                                                                                    ** GOTO lbl71
                                                                                                                }
                                                                                                                catch (ArrayIndexOutOfBoundsException v10) {
                                                                                                                    try {
                                                                                                                        throw ZkmStringPool.a("r", (Object)v10, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                    }
                                                                                                                    catch (ArrayIndexOutOfBoundsException v11) {
                                                                                                                        throw ZkmStringPool.a("r", (Object)v11, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                    }
                                                                                                                }
                                                                                                                {
                                                                                                                    if (v1 /* !! */  != false) return;
                                                                                                                }
                                                                                                                v1 /* !! */  = SpeedHelper2.l.player.isInLava();
                                                                                                            }
                                                                                                            try {
                                                                                                                v9 = var11_7;
lbl71:
                                                                                                                // 2 sources

                                                                                                                if (var2_3 >= 0L) {
                                                                                                                    if (v9 != null) break block122;
                                                                                                                    if (v1 /* !! */ ) {
                                                                                                                        return;
                                                                                                                    }
                                                                                                                }
                                                                                                                ** GOTO lbl84
                                                                                                            }
                                                                                                            catch (ArrayIndexOutOfBoundsException v12) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v12, (long)-3288500487327039884L, (long)var2_3);
                                                                                                            }
                                                                                                        }
                                                                                                        v1 /* !! */  = this.a.F.a();
                                                                                                    }
                                                                                                    try {
                                                                                                        v9 = var11_7;
lbl84:
                                                                                                        // 2 sources

                                                                                                        if (v9 != null) break block126;
                                                                                                    }
                                                                                                    catch (ArrayIndexOutOfBoundsException v13) {
                                                                                                        try {
                                                                                                            throw ZkmStringPool.a("r", (Object)v13, (long)-3288500487327039884L, (long)var2_3);
                                                                                                        }
                                                                                                        catch (ArrayIndexOutOfBoundsException v14) {
                                                                                                            try {
                                                                                                                throw ZkmStringPool.a("r", (Object)v14, (long)-3288500487327039884L, (long)var2_3);
                                                                                                            }
                                                                                                            catch (ArrayIndexOutOfBoundsException v15) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v15, (long)-3288500487327039884L, (long)var2_3);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    {
                                                                                                        if (v1 /* !! */ ) break block127;
                                                                                                        v16 = new Object[2];
                                                                                                        v16[1] = WebBlock.class;
                                                                                                        v16[0] = var9_6;
                                                                                                        v1 /* !! */  = ClientComponent94.o(v16);
                                                                                                        ** if (var11_7 != null) goto lbl-1000
                                                                                                    }
lbl-1000:
                                                                                                    // 1 sources

                                                                                                    {
                                                                                                        if (v1 /* !! */ ) {
                                                                                                            return;
                                                                                                        } else {
                                                                                                            ** GOTO lbl104
                                                                                                        }
                                                                                                    }
lbl-1000:
                                                                                                    // 1 sources

                                                                                                    {
                                                                                                        break block126;
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    v17 = this;
                                                                                                    if (var2_3 <= 0L || var11_7 != null) break block128;
                                                                                                    v18 = new Object[1];
                                                                                                    v18[0] = var5_4;
                                                                                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v17, (Object)v18, (long)-3296153692749433958L, (long)var2_3);
                                                                                                }
                                                                                                catch (ArrayIndexOutOfBoundsException v19) {
                                                                                                    throw ZkmStringPool.a("r", (Object)v19, (long)-3288500487327039884L, (long)var2_3);
                                                                                                }
                                                                                            }
                                                                                            if (v1 /* !! */ ) {
                                                                                                return;
                                                                                            }
                                                                                            v17 = this;
                                                                                        }
                                                                                        try {
                                                                                            v20 = var4_2.b;
                                                                                            if (var2_3 <= 0L || var11_7 != null) break block129;
                                                                                        }
                                                                                        catch (ArrayIndexOutOfBoundsException v21) {
                                                                                            try {
                                                                                                throw ZkmStringPool.a("r", (Object)v21, (long)-3288500487327039884L, (long)var2_3);
                                                                                            }
                                                                                            catch (ArrayIndexOutOfBoundsException v22) {
                                                                                                throw ZkmStringPool.a("r", (Object)v22, (long)-3288500487327039884L, (long)var2_3);
                                                                                            }
                                                                                        }
                                                                                        {
                                                                                            if (!v20) break block130;
                                                                                        }
                                                                                        v23 = 1.0f;
                                                                                        break block147;
                                                                                    }
                                                                                    v20 = var4_2.c;
                                                                                }
                                                                                try {
                                                                                    v23 = v20 != false ? -1.0f : 0.0f;
                                                                                }
                                                                                catch (ArrayIndexOutOfBoundsException v24) {
                                                                                    throw ZkmStringPool.a("r", (Object)v24, (long)-3288500487327039884L, (long)var2_3);
                                                                                }
                                                                            }
                                                                            try {
                                                                                v17.b = v23;
                                                                                v25 = this;
                                                                                v26 = var4_2.d;
                                                                                if (var2_3 <= 0L || var11_7 != null) break block131;
                                                                            }
                                                                            catch (ArrayIndexOutOfBoundsException v27) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v27, (long)-3288500487327039884L, (long)var2_3);
                                                                                }
                                                                                catch (ArrayIndexOutOfBoundsException v28) {
                                                                                    throw ZkmStringPool.a("r", (Object)v28, (long)-3288500487327039884L, (long)var2_3);
                                                                                }
                                                                            }
                                                                            {
                                                                                if (!v26) break block132;
                                                                            }
                                                                            v29 = 1.0f;
                                                                            break block148;
                                                                        }
                                                                        v26 = var4_2.e;
                                                                    }
                                                                    try {
                                                                        v29 = v26 != false ? -1.0f : 0.0f;
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException v30) {
                                                                        throw ZkmStringPool.a("r", (Object)v30, (long)-3288500487327039884L, (long)var2_3);
                                                                    }
                                                                }
                                                                try {
                                                                    v25.c = v29;
                                                                    v31 = new Object[1];
                                                                    v31[0] = var7_5;
                                                                    v32 = var4_2.a(v31);
                                                                    v33 = var11_7;
                                                                    if (var2_3 > 0L) {
                                                                        if (v33 != null) break block133;
                                                                    }
                                                                    ** GOTO lbl185
                                                                }
                                                                catch (ArrayIndexOutOfBoundsException v34) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v34, (long)-3288500487327039884L, (long)var2_3);
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException v35) {
                                                                        throw ZkmStringPool.a("r", (Object)v35, (long)-3288500487327039884L, (long)var2_3);
                                                                    }
                                                                }
                                                                {
                                                                    if (!v32) ** GOTO lbl337
                                                                }
                                                                var4_2.a(new Object[0]);
                                                                var4_2.b = true;
                                                                v32 = this.a.Q.a();
                                                            }
                                                            try {
                                                                v33 = var11_7;
lbl185:
                                                                // 2 sources

                                                                if (v33 != null) break block134;
                                                            }
                                                            catch (ArrayIndexOutOfBoundsException v36) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v36, (long)-3288500487327039884L, (long)var2_3);
                                                                }
                                                                catch (ArrayIndexOutOfBoundsException v37) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v37, (long)-3288500487327039884L, (long)var2_3);
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException v38) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v38, (long)-3288500487327039884L, (long)var2_3);
                                                                        }
                                                                        catch (ArrayIndexOutOfBoundsException v39) {
                                                                            throw ZkmStringPool.a("r", (Object)v39, (long)-3288500487327039884L, (long)var2_3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (v32) break block135;
                                                                v32 = SpeedHelper2.l.player.onGround();
                                                                v40 = var11_7;
                                                                if (var2_3 <= 0L) ** GOTO lbl210
                                                                if (v40 != null) break block134;
                                                            }
                                                            if (v32) {
                                                                var4_2.f = true;
                                                            }
                                                        }
                                                        v32 = (cfr_temp_0 = this.b - 0.0f) == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    }
                                                    try {
                                                        v40 = var11_7;
lbl210:
                                                        // 2 sources

                                                        if (var2_3 >= 0L) {
                                                            if (v40 != null) break block136;
                                                        }
                                                        ** GOTO lbl225
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException v41) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v41, (long)-3288500487327039884L, (long)var2_3);
                                                        }
                                                        catch (ArrayIndexOutOfBoundsException v42) {
                                                            throw ZkmStringPool.a("r", (Object)v42, (long)-3288500487327039884L, (long)var2_3);
                                                        }
                                                    }
                                                    {
                                                        if (!v32) break block137;
                                                    }
                                                    cfr_temp_1 = this.c - 0.0f;
                                                    v32 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                }
                                                try {
                                                    v40 = var11_7;
lbl225:
                                                    // 2 sources

                                                    if (v40 != null) break block138;
                                                    if (!v32) break block137;
                                                }
                                                catch (ArrayIndexOutOfBoundsException v43) {
                                                    throw ZkmStringPool.a("r", (Object)v43, (long)-3288500487327039884L, (long)var2_3);
                                                }
                                                v32 = true;
                                                break block138;
                                            }
                                            v32 = false;
                                        }
                                        var12_8 = v32;
                                        try {
                                            if (var2_3 > 0L && var12_8) {
                                            }
                                            ** GOTO lbl-1000
                                        }
                                        catch (ArrayIndexOutOfBoundsException v44) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v44, (long)-3288500487327039884L, (long)var2_3);
                                            }
                                            catch (ArrayIndexOutOfBoundsException v45) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v45, (long)-3288500487327039884L, (long)var2_3);
                                                }
                                                catch (ArrayIndexOutOfBoundsException v46) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v46, (long)-3288500487327039884L, (long)var2_3);
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException v47) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v47, (long)-3288500487327039884L, (long)var2_3);
                                                        }
                                                        catch (ArrayIndexOutOfBoundsException v48) {
                                                            throw ZkmStringPool.a("r", (Object)v48, (long)-3288500487327039884L, (long)var2_3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            v49 = this.a.R.a();
                                            v50 = SemiFullMode2.Off;
                                            if (var2_3 <= 0L || var11_7 != null) break block139;
                                            if (v49 == v50) ** GOTO lbl-1000
                                        }
                                        this.d = this.c;
                                        break block142;
lbl-1000:
                                        // 2 sources

                                        {
                                            v51 = this;
                                            if (var11_7 != null) break block140;
                                        }
                                        v49 = v51.a.R.a();
                                        v50 = SemiFullMode2.Full;
                                    }
                                    try {
                                        if (v49 == v50) {
                                        }
                                        ** GOTO lbl296
                                    }
                                    catch (ArrayIndexOutOfBoundsException v52) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v52, (long)-3288500487327039884L, (long)var2_3);
                                        }
                                        catch (ArrayIndexOutOfBoundsException v53) {
                                            throw ZkmStringPool.a("r", (Object)v53, (long)-3288500487327039884L, (long)var2_3);
                                        }
                                    }
                                    {
                                        v54 = this;
                                        v55 = this.e != false ? 1.0f : -1.0f;
                                    }
                                    try {
                                        v54.d = v55;
                                        v56 = var4_2;
                                        if (var2_3 <= 0L || var11_7 != null) break block141;
                                    }
                                    catch (ArrayIndexOutOfBoundsException v57) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v57, (long)-3288500487327039884L, (long)var2_3);
                                        }
                                        catch (ArrayIndexOutOfBoundsException v58) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v58, (long)-3288500487327039884L, (long)var2_3);
                                            }
                                            catch (ArrayIndexOutOfBoundsException v59) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v59, (long)-3288500487327039884L, (long)var2_3);
                                                }
                                                catch (ArrayIndexOutOfBoundsException v60) {
                                                    throw ZkmStringPool.a("r", (Object)v60, (long)-3288500487327039884L, (long)var2_3);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (!v56.f || !SpeedHelper2.l.player.onGround()) break block142;
                                    }
                                    try {
                                        this.e = this.e == false;
                                        break block142;
lbl296:
                                        // 1 sources

                                        v51 = this;
                                    }
                                    catch (ArrayIndexOutOfBoundsException v61) {
                                        throw ZkmStringPool.a("r", (Object)v61, (long)-3288500487327039884L, (long)var2_3);
                                    }
                                }
                                v51.d = 0.0f;
                            }
                            v56 = var4_2;
                        }
                        try {
                            cfr_temp_2 = this.d - 0.0f;
                            v62 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                            if (var11_7 != null) break block143;
                            if (v62 <= 0) break block144;
                        }
                        catch (ArrayIndexOutOfBoundsException v63) {
                            throw ZkmStringPool.a("r", (Object)v63, (long)-3288500487327039884L, (long)var2_3);
                        }
                        v62 = (float)true;
                        break block143;
                    }
                    v62 = (float)false;
                }
                try {
                    v56.d = v62;
                    v64 = var4_2;
                    cfr_temp_3 = this.d - 0.0f;
                    v65 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                    if (var11_7 != null) break block145;
                    if (v65 >= 0) break block146;
                }
                catch (ArrayIndexOutOfBoundsException v66) {
                    throw ZkmStringPool.a("r", (Object)v66, (long)-3288500487327039884L, (long)var2_3);
                }
                v65 = (float)true;
                break block145;
            }
            v65 = (float)false;
        }
        try {
            v64.e = v65;
            if (var2_3 < 0L) return;
            if (var11_7 == null) return;
lbl337:
            // 2 sources

            this.d = 0.0f;
            return;
        }
        catch (ArrayIndexOutOfBoundsException v67) {
            throw ZkmStringPool.a("r", (Object)v67, (long)-3288500487327039884L, (long)var2_3);
        }
    }
}

