/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket
 *  net.minecraft.network.protocol.game.ServerboundPaddleBoatPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.animal.equine.Horse
 *  net.minecraft.world.entity.animal.pig.Pig
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.vehicle.boat.AbstractBoat
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.NotNull
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent147;
import dev.boze.client.gui.components.ClientComponent148;
import dev.boze.client.gui.components.ClientComponent65;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.VehicleMoveC2SPacketAccessor;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.systems.modules.movement.BoatFly;
import dev.boze.client.utils.VectorHelper9;
import dev.boze.client.utils.data.ClientData46;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPaddleBoatPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PacketHelper9
extends ClientComponent65 {
    private static final double b;
    private Entity c;
    private boolean d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Vec3 i;
    private Vec3 j;
    private int k;
    private final LongState16 m;
    private VectorHelper9 n;
    private Vec3 o;
    private Vec3 p;
    private Vec3 q;
    private Vec3 r;
    private static final long s;
    private static final Map v;
    private static final long w;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PacketHelper9(BoatFly boatFly, long l) {
        block5: {
            l = s ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)8325478374551407580L, (long)l);
            super(boatFly);
            this.c = null;
            CallSite callSite2 = callSite;
            try {
                this.d = false;
                this.e = 0;
                this.f = -1;
                this.g = 0;
                this.h = 0;
                this.i = null;
                this.j = null;
                this.k = 0;
                this.m = new LongState16();
                this.n = null;
                this.o = null;
                this.p = null;
                this.q = null;
                this.r = null;
                if (callSite2 == false) break block5;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)8337079118045160086L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)8337079118045160086L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)8220021755899455899L, (long)l) == false ? 1 : 0) != 0, (long)8272232379864019021L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        boolean bl;
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        l = s ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)4297757696074370320L, (long)l);
        try {
            bl = entity instanceof AbstractBoat;
            if (callSite == false) return bl;
        }
        catch (RuntimeException runtimeException) {
            try {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)4185915227040836402L, (long)l);
            }
            catch (RuntimeException runtimeException2) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)4185915227040836402L, (long)l);
                }
                catch (RuntimeException runtimeException3) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)4185915227040836402L, (long)l);
                    }
                    catch (RuntimeException runtimeException4) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)4185915227040836402L, (long)l);
                        }
                        catch (RuntimeException runtimeException5) {
                            throw ZkmStringPool.a("r", (Object)runtimeException5, (long)4185915227040836402L, (long)l);
                        }
                    }
                }
            }
        }
        {
            if (bl) return true;
            if (entity instanceof Pig) return true;
        }
        if (!(entity instanceof Horse)) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] var1_1) {
        block27: {
            block28: {
                block29: {
                    block30: {
                        block26: {
                            block23: {
                                block24: {
                                    block25: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (var2_2 = PacketHelper9.s ^ var2_2) ^ 55326457396851L;
                                        var7_4 = PacketHelper9.l.player.getVehicle();
                                        var6_5 = ZkmStringPool.a("r", (long)8084826221908412517L, (long)var2_2);
                                        try {
                                            v0 = this;
                                            if (var6_5 != false) break block23;
                                        }
                                        catch (RuntimeException v1) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v1, (long)8073363879442293039L, (long)var2_2);
                                            }
                                            catch (RuntimeException v2) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v2, (long)8073363879442293039L, (long)var2_2);
                                                }
                                                catch (RuntimeException v3) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v3, (long)8073363879442293039L, (long)var2_2);
                                                    }
                                                    catch (RuntimeException v4) {
                                                        throw ZkmStringPool.a("r", (Object)v4, (long)8073363879442293039L, (long)var2_2);
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            v5 = new Object[2];
                                            v5[1] = var4_3;
                                            v5[0] = var7_4;
                                            if (ZkmStringPool.a("\u00fd", (Object)v0, (Object)v5, (long)8073128163944101652L, (long)var2_2) != false) break block24;
                                            if (var2_2 <= 0L) break block25;
                                            ** if (this.c == null) goto lbl30
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            this.c.setNoGravity(false);
                                        }
lbl30:
                                        // 2 sources

                                        this.c = null;
                                    }
                                    return;
                                }
                                v0 = this;
                            }
                            try {
                                v6 = v0.c;
                                v7 /* !! */  = var6_5;
                                if (var2_2 > 0L) {
                                    if (v7 /* !! */  != false) break block26;
                                }
                                ** GOTO lbl53
                            }
                            catch (RuntimeException v8) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v8, (long)8073363879442293039L, (long)var2_2);
                                }
                                catch (RuntimeException v9) {
                                    throw ZkmStringPool.a("r", (Object)v9, (long)8073363879442293039L, (long)var2_2);
                                }
                            }
                            {
                                if (v6 == var7_4) break block27;
                            }
                            v6 = this.c;
                        }
                        try {
                            v7 /* !! */  = var6_5;
lbl53:
                            // 2 sources

                            if (var2_2 <= 0L) break block28;
                            if (v7 /* !! */  != false) break block29;
                        }
                        catch (RuntimeException v10) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v10, (long)8073363879442293039L, (long)var2_2);
                            }
                            catch (RuntimeException v11) {
                                throw ZkmStringPool.a("r", (Object)v11, (long)8073363879442293039L, (long)var2_2);
                            }
                        }
                        {
                            if (v6 == null) break block30;
                        }
                        this.c.setNoGravity(false);
                    }
                    v6 = var7_4;
                }
                v7 /* !! */  = (CallSite)true;
            }
            v6.setNoGravity((boolean)v7 /* !! */ );
            this.c = var7_4;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block5: {
            long l;
            long l2;
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x46CB17C2DF19L;
                long l5 = l3 ^ 0x1D105E76D2C6L;
                l = l3 ^ 0x7EA7FE667170L;
                CallSite callSite = ZkmStringPool.a("r", (long)1628965822396837581L, (long)l2);
                try {
                    if (callSite != false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)1630994629871191943L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)1630994629871191943L, (long)l2);
                    }
                }
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (!ClientComponent80.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)1532760581192887453L, (long)l2);
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)1582073414533513079L, (long)l2);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] var1_1) {
        block26: {
            block28: {
                block27: {
                    block25: {
                        block24: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (var2_2 = PacketHelper9.s ^ var2_2) ^ 8973519952391L;
                            this.k = 0;
                            var6_4 = ZkmStringPool.a("r", (long)-3310195783656266565L, (long)var2_2);
                            try {
                                this.n = null;
                                this.o = null;
                                this.p = null;
                                if (var6_4 == false) break block24;
                                v0 = new Object[1];
                                v0[0] = var4_3;
                                if (!ClientComponent80.a(v0)) ** GOTO lbl52
                                ** GOTO lbl20
                            }
                            catch (RuntimeException v1) {
                                throw ZkmStringPool.a("r", (Object)v1, (long)-3189610547898219879L, (long)var2_2);
lbl20:
                                // 1 sources

                                try {
                                    v2 = this;
                                    ** GOTO lbl26
                                }
                                catch (RuntimeException v3) {
                                    throw ZkmStringPool.a("r", (Object)v3, (long)-3189610547898219879L, (long)var2_2);
lbl26:
                                    // 1 sources

                                    try {
                                        if (var2_2 <= 0L) ** GOTO lbl53
                                        if (!v2.a.R.a().booleanValue()) ** GOTO lbl52
                                        ** GOTO lbl33
                                    }
                                    catch (RuntimeException v4) {
                                        throw ZkmStringPool.a("r", (Object)v4, (long)-3189610547898219879L, (long)var2_2);
lbl33:
                                        // 1 sources

                                        try {
                                            v5 = this;
                                            ** GOTO lbl39
                                        }
                                        catch (RuntimeException v6) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v6, (long)-3189610547898219879L, (long)var2_2);
lbl39:
                                                // 1 sources

                                                if (v5.a.Q.a().booleanValue()) {
                                                }
                                                ** GOTO lbl52
                                            }
                                            catch (RuntimeException v7) {
                                                throw ZkmStringPool.a("r", (Object)v7, (long)-3189610547898219879L, (long)var2_2);
                                            }
                                        }
                                    }
                                }
                            }
                            this.q = PacketHelper9.l.player.position();
                            var7_5 = PacketHelper9.l.player.getViewVector(1.0f);
                            try {
                                this.r = new Vec3(var7_5.x, 0.0, var7_5.z).normalize();
                                v8 = var6_4;
                                if (var2_2 >= 0L) {
                                    if (v8 != false) break block25;
                                }
                                ** GOTO lbl62
lbl52:
                                // 4 sources

                                v2 = this;
lbl53:
                                // 2 sources

                                v2.q = null;
                            }
                            catch (RuntimeException v9) {
                                throw ZkmStringPool.a("r", (Object)v9, (long)-3189610547898219879L, (long)var2_2);
                            }
                        }
                        this.r = null;
                    }
                    try {
                        v8 = ZkmStringPool.a("r", (long)-3306740064657733228L, (long)var2_2);
lbl62:
                        // 2 sources

                        if (var2_2 >= 0L) {
                            if (v8 == false) break block26;
                            v8 = var6_4;
                        }
                        if (v8 == false) break block27;
                        ** GOTO lbl70
                    }
                    catch (RuntimeException v10) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v10, (long)-3189610547898219879L, (long)var2_2);
lbl70:
                            // 1 sources

                            v11 = false;
                            break block28;
                        }
                        catch (RuntimeException v12) {
                            throw ZkmStringPool.a("r", (Object)v12, (long)-3189610547898219879L, (long)var2_2);
                        }
                    }
                }
                v11 = true;
            }
            ZkmStringPool.a("r", (boolean)v11, (long)-3186258805887563275L, (long)var2_2);
        }
    }

    private Vec3 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        Vec3 vec33 = (Vec3)objectArray[2];
        Vec3 vec34 = vec3.subtract(vec32);
        double d = vec34.dot(vec33);
        return vec32.add(vec33.scale(d));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block5: {
            block6: {
                PacketHelper9 packetHelper9;
                block7: {
                    long l = (Long)objectArray[0];
                    CallSite callSite = ZkmStringPool.a("r", (long)-751715153465061945L, (long)l);
                    try {
                        if (l <= 0L) break block5;
                        packetHelper9 = this;
                        if (callSite != false) break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-745323484320488307L, (long)l);
                        }
                        catch (RuntimeException runtimeException2) {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-745323484320488307L, (long)l);
                        }
                    }
                    {
                        if (packetHelper9.c == null) break block7;
                    }
                    this.c.setNoGravity(false);
                }
                packetHelper9 = this;
            }
            packetHelper9.c = null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j(Object[] var1_1) {
        block35: {
            block36: {
                block33: {
                    block34: {
                        block31: {
                            block32: {
                                block30: {
                                    var2_2 = (Vec3)var1_1[0];
                                    var3_3 = (Long)var1_1[1];
                                    v0 = var3_3 = PacketHelper9.s ^ var3_3;
                                    var5_4 = v0 ^ 123133911335941L;
                                    var7_5 = v0 ^ 86891484479408L;
                                    var9_6 = ZkmStringPool.a("r", (long)5586459145738810833L, (long)var3_3);
                                    try {
                                        v1 = new Object[1];
                                        v1[0] = var5_4;
                                        if (ClientComponent80.a(v1) == false) return;
                                    }
                                    catch (RuntimeException v2) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v2, (long)5602018131053878427L, (long)var3_3);
                                        }
                                        catch (RuntimeException v3) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v3, (long)5602018131053878427L, (long)var3_3);
                                            }
                                            catch (RuntimeException v4) {
                                                throw ZkmStringPool.a("r", (Object)v4, (long)5602018131053878427L, (long)var3_3);
                                            }
                                        }
                                    }
                                    {
                                        v5 = this;
                                        v6 = var9_6;
                                        if (var3_3 < 0L) ** GOTO lbl32
                                        if (v6 != false) break block30;
                                        if (v5.c == null) return;
                                    }
                                    v5 = this;
                                }
                                try {
                                    v6 = var9_6;
lbl32:
                                    // 2 sources

                                    if (v6 != false) break block31;
                                }
                                catch (RuntimeException v7) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v7, (long)5602018131053878427L, (long)var3_3);
                                    }
                                    catch (RuntimeException v8) {
                                        throw ZkmStringPool.a("r", (Object)v8, (long)5602018131053878427L, (long)var3_3);
                                    }
                                }
                                {
                                    if (!v5.d) break block32;
                                    return;
                                }
                            }
                            this.c.setYRot(Mth.wrapDegrees((float)PacketHelper9.l.player.getYRot()));
                            v5 = this;
                        }
                        v5.c.setDeltaMovement(Vec3.ZERO);
                        var10_7 = var2_2.x() - this.c.getX();
                        var12_8 = var2_2.y() - this.c.getY();
                        var14_9 = var2_2.z() - this.c.getZ();
                        try {
                            v9 = this.h;
                            if (var3_3 <= 0L || var9_6 != false) break block33;
                        }
                        catch (RuntimeException v10) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v10, (long)5602018131053878427L, (long)var3_3);
                            }
                            catch (RuntimeException v11) {
                                throw ZkmStringPool.a("r", (Object)v11, (long)5602018131053878427L, (long)var3_3);
                            }
                        }
                        {
                            if (v9 <= (int)PacketHelper9.w) break block34;
                        }
                        this.c.absSnapTo(this.c.getX(), this.c.getY() - 0.04, this.c.getZ());
                        v12 = new Object[1];
                        v12[0] = var7_5;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)5591386275586295163L, (long)var3_3);
                    }
                    try {
                        if (var3_3 > 0L) {
                            this.c.absSnapTo(var2_2.x(), var2_2.y(), var2_2.z());
                        }
                        v9 = (cfr_temp_0 = var10_7 - 0.0) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    }
                    catch (RuntimeException v13) {
                        throw ZkmStringPool.a("r", (Object)v13, (long)5602018131053878427L, (long)var3_3);
                    }
                }
                try {
                    if (var3_3 >= 0L) {
                        if (v9 != 0) break block35;
                    }
                    ** GOTO lbl88
                }
                catch (RuntimeException v14) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v14, (long)5602018131053878427L, (long)var3_3);
                    }
                    catch (RuntimeException v15) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v15, (long)5602018131053878427L, (long)var3_3);
                        }
                        catch (RuntimeException v16) {
                            throw ZkmStringPool.a("r", (Object)v16, (long)5602018131053878427L, (long)var3_3);
                        }
                    }
                }
                {
                    cfr_temp_1 = var12_8 - 0.0;
                    v9 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
lbl88:
                    // 2 sources

                    if (var9_6 != false) break block36;
                    if (v9 != 0) break block35;
                }
                cfr_temp_2 = var14_9 - 0.0;
                v9 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            if (v9 == 0) return;
        }
        v17 = new Object[1];
        v17[0] = var7_5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)5591386275586295163L, (long)var3_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] objectArray) {
        Entity entity;
        long l;
        long l2;
        block6: {
            l2 = (Long)objectArray[0];
            long l3 = l2 = s ^ l2;
            long l4 = l3 ^ 0x10BFFFC7CFDBL;
            l = l3 ^ 0x79CA24D1C48L;
            CallSite callSite = ZkmStringPool.a("r", (long)457513093383208463L, (long)l2);
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                if (!ClientComponent80.a(objectArray2)) return;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)459405153394480965L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)459405153394480965L, (long)l2);
                }
            }
            {
                entity = this.c;
                if (callSite != false) break block6;
            }
            if (entity == null) {
                return;
            }
            entity = this.c;
        }
        CallSite callSite = ZkmStringPool.a("r", (Object)entity, (long)l, (double)0.0, (long)361952319223371985L, (long)l2);
        PacketHelper9.l.player.connection.send((Packet)callSite);
        PacketHelper9.l.player.connection.send((Packet)ZkmStringPool.a("r", (Object)this.c, (long)l, (double)1000.0, (long)361952319223371985L, (long)l2));
        this.d = true;
        this.e = 0;
    }

    private static ServerboundMoveVehiclePacket a(@NotNull Entity entity, long l, double d) {
        l = s ^ l;
        CallSite callSite = ZkmStringPool.a("r", (Object)entity, (long)-5869786404489965147L, (long)l);
        VehicleMoveC2SPacketAccessor vehicleMoveC2SPacketAccessor = (VehicleMoveC2SPacketAccessor)((Object)callSite);
        vehicleMoveC2SPacketAccessor.setPosition(ZkmStringPool.a("\u00fd", (Object)callSite, (long)-5858370188880175539L, (long)l).add(0.0, d, 0.0));
        return callSite;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        block28: {
            block27: {
                block26: {
                    block25: {
                        block24: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (var2_2 = PacketHelper9.s ^ var2_2) ^ 49726783940976L;
                            var6_4 = ZkmStringPool.a("r", (long)7095577000500237516L, (long)var2_2);
                            try {
                                v0 = this;
                                if (var6_4 == false) break block24;
                            }
                            catch (RuntimeException v1) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v1, (long)7190953183410369262L, (long)var2_2);
                                }
                                catch (RuntimeException v2) {
                                    throw ZkmStringPool.a("r", (Object)v2, (long)7190953183410369262L, (long)var2_2);
                                }
                            }
                            {
                                if (v0.c == null) return false;
                            }
                            v0 = this;
                        }
                        try {
                            v3 = v0.i;
                            if (var2_2 < 0L || var6_4 == false) break block25;
                        }
                        catch (RuntimeException v4) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v4, (long)7190953183410369262L, (long)var2_2);
                            }
                            catch (RuntimeException v5) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v5, (long)7190953183410369262L, (long)var2_2);
                                }
                                catch (RuntimeException v6) {
                                    throw ZkmStringPool.a("r", (Object)v6, (long)7190953183410369262L, (long)var2_2);
                                }
                            }
                        }
                        {
                            if (v3 == null) return false;
                            v7 = this;
                            if (var2_2 <= 0L) break block26;
                        }
                        v3 = v7.j;
                    }
                    try {
                        if (v3 == null) {
                            return false;
                        }
                    }
                    catch (RuntimeException v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)7190953183410369262L, (long)var2_2);
                    }
                    v7 = this;
                }
                try {
                    v9 = new Object[4];
                    v9[3] = 1.5;
                    v9[2] = var4_3;
                    v9[1] = this.i;
                    v9[0] = v7.c;
                    v10 /* !! */  = ZkmStringPool.a("r", (Object)v9, (long)7017877344941803495L, (long)var2_2);
                    v11 = var6_4;
                    if (var2_2 >= 0L) {
                        if (v11 == false) break block27;
                    }
                    ** GOTO lbl68
                }
                catch (RuntimeException v12) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v12, (long)7190953183410369262L, (long)var2_2);
                    }
                    catch (RuntimeException v13) {
                        throw ZkmStringPool.a("r", (Object)v13, (long)7190953183410369262L, (long)var2_2);
                    }
                }
                {
                    if (v10 /* !! */  == false) break block28;
                }
                cfr_temp_0 = this.i.y - this.j.y - -0.03125;
                v10 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
            }
            try {
                v11 = var6_4;
lbl68:
                // 2 sources

                if (v11 == false) return (boolean)v10 /* !! */ ;
                if (v10 /* !! */  <= 0) break block28;
            }
            catch (RuntimeException v14) {
                throw ZkmStringPool.a("r", (Object)v14, (long)7190953183410369262L, (long)var2_2);
            }
            v10 /* !! */  = (CallSite)true;
            return (boolean)v10 /* !! */ ;
        }
        v10 /* !! */  = (CallSite)false;
        return (boolean)v10 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private VectorHelper9 a(Object[] var1_1) {
        block103: {
            block102: {
                block101: {
                    block100: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = PacketHelper9.s ^ var2_2;
                        var4_3 = v0 ^ 8867298019111L;
                        var6_4 = v0 ^ 122889166301688L;
                        var8_5 = v0 ^ 128791771140302L;
                        var10_6 = v0 ^ 61503465837991L;
                        var12_7 = v0 ^ 90097847117972L;
                        var14_8 = v0 ^ 48764220552069L;
                        var16_9 = v0 ^ 85992133552820L;
                        var18_10 = v0 ^ 94312901501357L;
                        var20_11 = v0 ^ 98728813200849L;
                        var22_12 = ZkmStringPool.a("r", (long)7057340263354505028L, (long)var2_2);
                        try {
                            if (this.a.Q.a() == false) return null;
                            ** GOTO lbl21
                        }
                        catch (RuntimeException v1) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v1, (long)6936491163076702566L, (long)var2_2);
lbl21:
                                // 1 sources

                                v2 = new Object[1];
                                v2[0] = var6_4;
                                v3 = ClientComponent80.a(v2);
                            }
                            catch (RuntimeException v4) {
                                throw ZkmStringPool.a("r", (Object)v4, (long)6936491163076702566L, (long)var2_2);
                            }
                        }
                        try {
                            if (v3 == false) return null;
                            v5 = this;
                            ** GOTO lbl35
                        }
                        catch (RuntimeException v6) {
                            throw ZkmStringPool.a("r", (Object)v6, (long)6936491163076702566L, (long)var2_2);
lbl35:
                            // 1 sources

                            try {
                                if (v5.c == null) return null;
                                ** GOTO lbl41
                            }
                            catch (RuntimeException v7) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v7, (long)6936491163076702566L, (long)var2_2);
lbl41:
                                    // 1 sources

                                    v8 = this;
                                }
                                catch (RuntimeException v9) {
                                    throw ZkmStringPool.a("r", (Object)v9, (long)6936491163076702566L, (long)var2_2);
                                }
                            }
                        }
                        try {
                            v10 = new Object[2];
                            v10[1] = this.a.W.a(new Object[0]) * 1000.0;
                            v10[0] = var14_8;
                            if (!v8.m.a(v10)) {
                                return null;
                            }
                        }
                        catch (RuntimeException v11) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v11, (long)6936491163076702566L, (long)var2_2);
                            }
                            catch (RuntimeException v12) {
                                throw ZkmStringPool.a("r", (Object)v12, (long)6936491163076702566L, (long)var2_2);
                            }
                        }
                        var23_13 = false;
                        try {
                            v13 = this;
                            if (!v13.a.Y.a().booleanValue()) break block100;
                            ** GOTO lbl68
                        }
                        catch (RuntimeException v14) {
                            throw ZkmStringPool.a("r", (Object)v14, (long)6936491163076702566L, (long)var2_2);
lbl68:
                            // 1 sources

                            try {
                                v15 = this;
                                ** GOTO lbl74
                            }
                            catch (RuntimeException v16) {
                                throw ZkmStringPool.a("r", (Object)v16, (long)6936491163076702566L, (long)var2_2);
lbl74:
                                // 1 sources

                                try {
                                    if (v15.n == null) break block100;
                                    ** GOTO lbl80
                                }
                                catch (RuntimeException v17) {
                                    throw ZkmStringPool.a("r", (Object)v17, (long)6936491163076702566L, (long)var2_2);
lbl80:
                                    // 1 sources

                                    try {
                                        v18 = this;
                                        ** GOTO lbl86
                                    }
                                    catch (RuntimeException v19) {
                                        throw ZkmStringPool.a("r", (Object)v19, (long)6936491163076702566L, (long)var2_2);
lbl86:
                                        // 1 sources

                                        try {
                                            v20 = new Object[1];
                                            v20[0] = var8_5;
                                            if (!v18.n.a(v20)) break block100;
                                            ** GOTO lbl95
                                        }
                                        catch (RuntimeException v21) {
                                            throw ZkmStringPool.a("r", (Object)v21, (long)6936491163076702566L, (long)var2_2);
lbl95:
                                            // 1 sources

                                            try {
                                                v22 = this;
                                                ** GOTO lbl101
                                            }
                                            catch (RuntimeException v23) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v23, (long)6936491163076702566L, (long)var2_2);
lbl101:
                                                    // 1 sources

                                                    if (!((double)v22.n.d / (double)this.n.c.size() < 0.5)) break block100;
                                                }
                                                catch (RuntimeException v24) {
                                                    throw ZkmStringPool.a("r", (Object)v24, (long)6936491163076702566L, (long)var2_2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        var24_14 = this.c.getBoundingBox().inflate(this.a.X.a(new Object[0]).doubleValue(), 0.0, this.a.X.a(new Object[0]).doubleValue());
                        for (var25_15 = this.n.d; var25_15 < this.n.c.size(); ++var25_15) {
                            var26_17 = (Vec3)this.n.c.get(var25_15);
                            var24_14 = var24_14.move((Vec3)var26_17);
                            try {
                                try {
                                    v25 = PacketHelper9.l.level.getEntities((Entity)PacketHelper9.l.player, (AABB)var24_14, (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$pathFind$0(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)Z)()).isEmpty();
                                }
                                catch (RuntimeException v26) {
                                    throw ZkmStringPool.a("r", (Object)v26, (long)6936491163076702566L, (long)var2_2);
                                }
                                if (v25) continue;
                            }
                            catch (RuntimeException v27) {
                                throw ZkmStringPool.a("r", (Object)v27, (long)6936491163076702566L, (long)var2_2);
                            }
                            var23_13 = true;
                        }
                        try {
                            if (!var23_13) {
                                return this.n;
                            }
                        }
                        catch (RuntimeException v28) {
                            throw ZkmStringPool.a("r", (Object)v28, (long)6936491163076702566L, (long)var2_2);
                        }
                    }
                    var24_14 = this.c.position();
                    try {
                        v29 = this;
                        if (!v29.a.R.a().booleanValue()) ** GOTO lbl165
                        ** GOTO lbl136
                    }
                    catch (RuntimeException v30) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v30, (long)6936491163076702566L, (long)var2_2);
lbl136:
                            // 1 sources

                            v31 = this;
                        }
                        catch (RuntimeException v32) {
                            throw ZkmStringPool.a("r", (Object)v32, (long)6936491163076702566L, (long)var2_2);
                        }
                    }
                    try {
                        if (v31.q == null) ** GOTO lbl165
                        ** GOTO lbl146
                    }
                    catch (RuntimeException v33) {
                        throw ZkmStringPool.a("r", (Object)v33, (long)6936491163076702566L, (long)var2_2);
lbl146:
                        // 1 sources

                        try {
                            v34 = this.r;
                            ** GOTO lbl152
                        }
                        catch (RuntimeException v35) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v35, (long)6936491163076702566L, (long)var2_2);
lbl152:
                                // 1 sources

                                if (v34 != null) {
                                }
                                ** GOTO lbl165
                            }
                            catch (RuntimeException v36) {
                                throw ZkmStringPool.a("r", (Object)v36, (long)6936491163076702566L, (long)var2_2);
                            }
                        }
                    }
                    v37 = new Object[3];
                    v37[2] = this.r;
                    v37[1] = this.q;
                    v37[0] = var24_14;
                    var26_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)6976803809883122584L, (long)var2_2);
                    var25_16 = var26_17.add(this.r.scale((double)this.a.U.a(new Object[0]).intValue() * this.a.K.a(new Object[0]) * 19.9));
                    try {
                        break block101;
lbl165:
                        // 3 sources

                        v38 = PacketHelper9.l.player.getViewVector(1.0f);
                    }
                    catch (RuntimeException v39) {
                        throw ZkmStringPool.a("r", (Object)v39, (long)6936491163076702566L, (long)var2_2);
                    }
                    var26_17 = v38;
                    var26_17 = new Vec3(var26_17.x, 0.0, var26_17.z).normalize();
                    var25_16 = var24_14.add(var26_17.scale(Math.min((double)this.a.U.a(new Object[0]).intValue() * this.a.K.a(new Object[0]) * 19.9, 200.0)));
                }
                var26_17 = new ClientComponent147(BlockPos.containing((Position)var24_14), BlockPos.containing((double)var25_16.x, (double)var24_14.y, (double)var25_16.z), new ClientData46(true, true, true, true), var4_3);
                try {
                    v40 = this.a.R.a();
                    if (!v40) break block102;
                    ** GOTO lbl181
                }
                catch (RuntimeException v41) {
                    throw ZkmStringPool.a("r", (Object)v41, (long)6936491163076702566L, (long)var2_2);
lbl181:
                    // 1 sources

                    try {
                        v42 = this.q;
                        ** GOTO lbl187
                    }
                    catch (RuntimeException v43) {
                        throw ZkmStringPool.a("r", (Object)v43, (long)6936491163076702566L, (long)var2_2);
lbl187:
                        // 1 sources

                        try {
                            if (v42 == null) break block102;
                            ** GOTO lbl193
                        }
                        catch (RuntimeException v44) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v44, (long)6936491163076702566L, (long)var2_2);
lbl193:
                                // 1 sources

                                v45 = this.r;
                            }
                            catch (RuntimeException v46) {
                                throw ZkmStringPool.a("r", (Object)v46, (long)6936491163076702566L, (long)var2_2);
                            }
                        }
                    }
                }
                try {
                    if (v45 != null) {
                        v47 = new Object[3];
                        v47[2] = (double)BoatFly.x.S.a(new Object[0]).intValue();
                        v47[1] = this.r;
                        v47[0] = this.q;
                        var26_17.b(v47);
                    }
                }
                catch (RuntimeException v48) {
                    throw ZkmStringPool.a("r", (Object)v48, (long)6936491163076702566L, (long)var2_2);
                }
            }
            while (true) {
                if (var26_17.q(new Object[0])) break;
                {
                    catch (RuntimeException v49) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v49, (long)6936491163076702566L, (long)var2_2);
                        }
                        catch (RuntimeException v50) {
                            throw ZkmStringPool.a("r", (Object)v50, (long)6936491163076702566L, (long)var2_2);
                        }
                    }
                }
                try {
                    v51 = var26_17.r(new Object[0]);
                    if (v51) break;
                    ** GOTO lbl226
                }
                catch (RuntimeException v52) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v52, (long)6936491163076702566L, (long)var2_2);
lbl226:
                        // 1 sources

                        v53 = new Object[1];
                        v53[0] = var18_10;
                        var26_17.a(v53);
                        continue;
                    }
                    catch (RuntimeException v54) {
                        throw ZkmStringPool.a("r", (Object)v54, (long)6936491163076702566L, (long)var2_2);
                    }
                }
                break;
            }
            try {
                if (!var26_17.q(new Object[0])) break block103;
            }
            catch (RuntimeException v55) {
                throw ZkmStringPool.a("r", (Object)v55, (long)6936491163076702566L, (long)var2_2);
            }
            var27_18 = this.a.K.a(new Object[0]) * 19.99;
            this.k = 0;
            v56 = new Object[1];
            v56[0] = var12_7;
            v57 = new Object[4];
            v57[3] = var27_18;
            v57[2] = var27_18;
            v57[1] = var26_17.b(v56);
            v57[0] = var20_11;
            return ClientComponent148.a(v57);
        }
        try {
            try {
                if (var26_17.r(new Object[0]) == false) return null;
            }
            catch (RuntimeException v58) {
                throw ZkmStringPool.a("r", (Object)v58, (long)6936491163076702566L, (long)var2_2);
            }
            ++this.k;
            v59 = this;
            ** GOTO lbl266
        }
        catch (RuntimeException v60) {
            try {
                throw ZkmStringPool.a("r", (Object)v60, (long)6936491163076702566L, (long)var2_2);
lbl266:
                // 1 sources

                v61 = v59.k;
            }
            catch (RuntimeException v62) {
                throw ZkmStringPool.a("r", (Object)v62, (long)6936491163076702566L, (long)var2_2);
            }
        }
        try {
            if (v61 >= this.a.V.a(new Object[0])) {
                v63 = new Object[2];
                v63[1] = false;
                v63[0] = var10_6;
                this.a.Q.a(v63);
                v64 = new Object[3];
                v64[2] = new Object[0];
                v64[1] = var16_9;
                v64[0] = "Failed to find path, disabling auto-pilot";
                ChatImpl.f(v64);
                return null;
            }
        }
        catch (RuntimeException v65) {
            throw ZkmStringPool.a("r", (Object)v65, (long)6936491163076702566L, (long)var2_2);
        }
        this.m.a(new Object[0]);
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Vec3 b(Object[] var1_1) {
        block16: {
            block14: {
                block15: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = PacketHelper9.s ^ var2_2;
                    var4_3 = v0 ^ 68121904700127L;
                    var6_4 = v0 ^ 69343372220942L;
                    var8_5 = v0 ^ 132576261324415L;
                    v1 = new Object[1];
                    v1[0] = var8_5;
                    var11_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-1588640444273878939L, (long)var2_2);
                    var10_7 = ZkmStringPool.a("r", (long)-1449599143140647595L, (long)var2_2);
                    try {
                        v2 = var11_6;
                        if (var10_7 == false) break block14;
                    }
                    catch (RuntimeException v3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-1562162892403885193L, (long)var2_2);
                        }
                        catch (RuntimeException v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-1562162892403885193L, (long)var2_2);
                        }
                    }
                    if (v2 != null) break block15;
                    return Vec3.ZERO;
                }
                v2 = var11_6;
            }
            v5 = new Object[1];
            v5[0] = var6_4;
            var12_8 = v2.a(v5);
            try {
                v6 = var12_8;
                if (var2_2 < 0L || var10_7 == false) ** GOTO lbl45
            }
            catch (RuntimeException v7) {
                try {
                    throw ZkmStringPool.a("r", (Object)v7, (long)-1562162892403885193L, (long)var2_2);
                }
                catch (RuntimeException v8) {
                    throw ZkmStringPool.a("r", (Object)v8, (long)-1562162892403885193L, (long)var2_2);
                }
            }
            if (v6 != null) break block16;
            return Vec3.ZERO;
        }
        block12: while (true) {
            v6 = var12_8;
lbl45:
            // 2 sources

            do {
                block17: {
                    try {
                        if (var2_2 <= 0L) return v6;
                        if (!(v6.lengthSqr() < 0.25)) break block17;
                        v9 = new Object[1];
                        v9[0] = var4_3;
                        if (!var11_6.a(v9)) break block17;
                    }
                    catch (RuntimeException v10) {
                        throw ZkmStringPool.a("r", (Object)v10, (long)-1562162892403885193L, (long)var2_2);
                    }
                    v11 = new Object[1];
                    v11[0] = var6_4;
                    var12_8 = var12_8.add(var11_6.a(v11));
                    if (var10_7 != false) continue block12;
                }
                var12_8 = new Vec3(var12_8.x, 0.0, var12_8.z);
                this.o = this.c.position();
                this.p = this.o.add(var12_8);
                this.n = var11_6;
                v6 = var12_8;
            } while (var2_2 < 0L);
            break;
        }
        return v6;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void f(Object[] var1_1) {
        block16: {
            block15: {
                block13: {
                    block14: {
                        var3_2 = (Long)var1_1[0];
                        var2_3 = (SingletonHolder5)var1_1[1];
                        var5_4 = var3_2 ^ 104956690614419L;
                        ++this.g;
                        var7_5 = ZkmStringPool.a("r", (long)8837195569449157362L, (long)var3_2);
                        try {
                            v0 = this.g % this.a.O.a(new Object[0]);
                            if (var7_5 != false) break block13;
                        }
                        catch (RuntimeException v1) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v1, (long)8835303518460029880L, (long)var3_2);
                            }
                            catch (RuntimeException v2) {
                                throw ZkmStringPool.a("r", (Object)v2, (long)8835303518460029880L, (long)var3_2);
                            }
                        }
                        {
                            if (v0 != 0) break block14;
                        }
                        v3 = new Object[1];
                        v3[0] = var5_4;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)8843812116025766488L, (long)var3_2);
                    }
                    v0 = (int)this.d;
                }
                try {
                    v4 /* !! */  = var7_5;
                    if (var3_2 > 0L) {
                        if (v4 /* !! */  != false) break block15;
                        if (v0 == 0) {
                            return;
                        }
                    }
                    ** GOTO lbl46
                }
                catch (RuntimeException v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)8835303518460029880L, (long)var3_2);
                }
                try {
                    ++this.e;
                    v6 = this;
                    if (var7_5 != false) break block16;
                    v0 = v6.e;
                }
                catch (RuntimeException v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)8835303518460029880L, (long)var3_2);
                }
            }
            try {
                v4 /* !! */  = (CallSite)this.a.O.a(new Object[0]);
lbl46:
                // 2 sources

                if (v0 <= v4 /* !! */ ) return;
                v6 = this;
            }
            catch (RuntimeException v8) {
                throw ZkmStringPool.a("r", (Object)v8, (long)8835303518460029880L, (long)var3_2);
            }
        }
        v9 = new Object[1];
        v9[0] = var5_4;
        ZkmStringPool.a("\u00fd", (Object)v6, (Object)v9, (long)8843812116025766488L, (long)var3_2);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState10 moduleState10 = (ModuleState10)objectArray[1];
    }

    @Override
    public boolean c(Object[] objectArray) {
        ClientboundMoveVehiclePacket clientboundMoveVehiclePacket = (ClientboundMoveVehiclePacket)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0xC6BA08F5DC3L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = clientboundMoveVehiclePacket;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2950245832820854238L, (long)l);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void l(Object[] var1_1) {
        block17: {
            block15: {
                block16: {
                    block14: {
                        block13: {
                            var4_2 = (ClientboundMoveVehiclePacket)var1_1[0];
                            var2_3 = (Long)var1_1[1];
                            v0 = var2_3 = PacketHelper9.s ^ var2_3;
                            var5_4 = v0 ^ 60613862880980L;
                            var7_5 = v0 ^ 119827615709963L;
                            var9_6 = v0 ^ 85733635438036L;
                            var11_7 = v0 ^ 35199912584519L;
                            this.d = false;
                            this.e = 0;
                            var13_8 = ZkmStringPool.a("r", (long)4563921185677903616L, (long)var2_3);
                            try {
                                this.g = 0;
                                v1 = this;
                                if (var13_8 != false) break block13;
                            }
                            catch (RuntimeException v2) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v2, (long)4570877724558356042L, (long)var2_3);
                                }
                                catch (RuntimeException v3) {
                                    throw ZkmStringPool.a("r", (Object)v3, (long)4570877724558356042L, (long)var2_3);
                                }
                            }
                            {
                                v4 = new Object[1];
                                v4[0] = var7_5;
                                ZkmStringPool.a("\u00fd", (Object)v1, (Object)v4, (long)4361740961353041232L, (long)var2_3);
                                v5 = new Object[1];
                                v5[0] = var5_4;
                                if (!ClientComponent80.a(v5)) ** GOTO lbl35
                            }
                            v1 = this;
                        }
                        try {
                            if (v1.c != null) break block14;
lbl35:
                            // 2 sources

                            return;
                        }
                        catch (RuntimeException v6) {
                            throw ZkmStringPool.a("r", (Object)v6, (long)4570877724558356042L, (long)var2_3);
                        }
                    }
                    var14_9 = ZkmStringPool.a("\u00fd", (Object)var4_2, (long)4518252197759404989L, (long)var2_3);
                    try {
                        v7 = this.c;
                        v8 = var14_9.x;
                        v9 = var14_9.y;
                        v10 = var14_9.z;
                        if (var2_3 <= 0L) break block15;
                        v7.absSnapTo(v8, v9, v10);
                        PacketHelper9.l.player.connection.send((Packet)ZkmStringPool.a("r", (Object)this.c, (long)var11_7, (double)0.0, (long)4326497064460755422L, (long)var2_3));
                        this.j = this.i;
                        this.i = this.c.position();
                        v7 = this.c;
                        v11 = this;
                        if (var13_8 != false) break block16;
                    }
                    catch (RuntimeException v12) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v12, (long)4570877724558356042L, (long)var2_3);
                        }
                        catch (RuntimeException v13) {
                            throw ZkmStringPool.a("r", (Object)v13, (long)4570877724558356042L, (long)var2_3);
                        }
                    }
                    {
                        v14 = new Object[4];
                        v14[3] = 1.5;
                        v14[2] = var9_6;
                        v14[1] = v11.i;
                        v14[0] = v7;
                        if (ZkmStringPool.a("r", (Object)v14, (long)4449805487586466627L, (long)var2_3) == false) break block17;
                    }
                    this.f *= -1;
                    v7 = this.c;
                    v11 = this;
                }
                v8 = v11.c.getX();
                v9 = this.c.getY() + (double)this.f * 0.04;
                v10 = this.c.getZ();
            }
            v7.absSnapTo(v8, v9, v10);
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
    public boolean a(Object[] var1_1) {
        block37: {
            block36: {
                block35: {
                    block32: {
                        block33: {
                            block34: {
                                block31: {
                                    var2_2 = (Long)var1_1[0];
                                    v0 = var2_2;
                                    var4_3 = v0 ^ 78527869106682L;
                                    var6_4 = v0 ^ 27295832672657L;
                                    var8_5 = v0 ^ 55071970158589L;
                                    var10_6 = v0 ^ 88219640311421L;
                                    var12_7 = v0 ^ 36070562015204L;
                                    var14_8 = v0 ^ 106629127027318L;
                                    var16_9 = ZkmStringPool.a("r", (long)-1119075889707235282L, (long)var2_2);
                                    try {
                                        v1 = new Object[1];
                                        v1[0] = var4_3;
                                        v2 = ClientComponent80.a(v1);
                                        if (var16_9 != false) return v2;
                                    }
                                    catch (RuntimeException v3) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v3, (long)-1134496602275831452L, (long)var2_2);
                                        }
                                        catch (RuntimeException v4) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v4, (long)-1134496602275831452L, (long)var2_2);
                                            }
                                            catch (RuntimeException v5) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v5, (long)-1134496602275831452L, (long)var2_2);
                                                }
                                                catch (RuntimeException v6) {
                                                    throw ZkmStringPool.a("r", (Object)v6, (long)-1134496602275831452L, (long)var2_2);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (v2 == false) return false;
                                        v7 = this;
                                        v8 /* !! */  = var16_9;
                                        if (var2_2 <= 0L) ** GOTO lbl41
                                        if (v8 /* !! */  != false) break block31;
                                    }
                                    if (v7.c == null) {
                                        return false;
                                    }
                                    v7 = this;
                                }
                                try {
                                    v8 /* !! */  = var16_9;
lbl41:
                                    // 2 sources

                                    if (var2_2 <= 0L) break block32;
                                    if (v8 /* !! */  != false) break block33;
                                }
                                catch (RuntimeException v9) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v9, (long)-1134496602275831452L, (long)var2_2);
                                    }
                                    catch (RuntimeException v10) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v10, (long)-1134496602275831452L, (long)var2_2);
                                        }
                                        catch (RuntimeException v11) {
                                            throw ZkmStringPool.a("r", (Object)v11, (long)-1134496602275831452L, (long)var2_2);
                                        }
                                    }
                                }
                                {
                                    v12 = new Object[1];
                                    v12[0] = var12_7;
                                    if (ZkmStringPool.a("\u00fd", (Object)v7, (Object)v12, (long)-932979729852664360L, (long)var2_2) == false) break block34;
                                    ++this.h;
                                    v13 /* !! */  = var16_9;
                                    if (var2_2 >= 0L) {
                                        if (!v13 /* !! */ ) break block35;
                                    }
                                    ** GOTO lbl-1000
                                }
                            }
                            v7 = this;
                        }
                        v8 /* !! */  = (CallSite)false;
                    }
                    v7.h = (int)v8 /* !! */ ;
                }
                try {
                    v13 /* !! */  = this.a.Q.a();
                }
                catch (RuntimeException v14) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v14, (long)-1134496602275831452L, (long)var2_2);
                    }
                    catch (RuntimeException v15) {
                        throw ZkmStringPool.a("r", (Object)v15, (long)-1134496602275831452L, (long)var2_2);
                    }
                }
lbl-1000:
                // 2 sources

                {
                    if (!v13 /* !! */ ) break block36;
                }
                v16 = new Object[1];
                v16[0] = var14_8;
                if (ClientComponent94.m(v16)) break block36;
                v17 = new Object[1];
                v17[0] = var10_6;
                var17_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-1012925615095150716L, (long)var2_2);
                v18 /* !! */  = var16_9;
                if (var2_2 <= 0L) return (boolean)v18 /* !! */ ;
                if (v18 /* !! */  == false) break block37;
            }
            var18_11 = Mth.wrapDegrees((float)PacketHelper9.l.player.getYRot());
            v19 = new Object[2];
            v19[1] = Float.valueOf(var18_11);
            v19[0] = var8_5;
            var17_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-920076807684355771L, (long)var2_2);
        }
        v20 = new Object[2];
        v20[1] = var6_4;
        v20[0] = this.c.position().add((Vec3)var17_10);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-1028262500891509417L, (long)var2_2);
        v18 /* !! */  = (CallSite)true;
        return (boolean)v18 /* !! */ ;
    }

    @Override
    public boolean b(Object[] objectArray) {
        return true;
    }

    @Override
    public void g(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] objectArray) {
        block16: {
            Object object;
            ModuleState11 moduleState11;
            block15: {
                block13: {
                    ModuleState11 moduleState112;
                    block14: {
                        long l = (Long)objectArray[0];
                        moduleState112 = (ModuleState11)objectArray[1];
                        CallSite callSite = ZkmStringPool.a("r", (long)5898065315294505356L, (long)l);
                        try {
                            moduleState11 = moduleState112;
                            if (callSite != false) break block13;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)5900674381542293702L, (long)l);
                            }
                            catch (RuntimeException runtimeException2) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5900674381542293702L, (long)l);
                                }
                                catch (RuntimeException runtimeException3) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)5900674381542293702L, (long)l);
                                    }
                                    catch (RuntimeException runtimeException4) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException4, (long)5900674381542293702L, (long)l);
                                    }
                                }
                            }
                        }
                        {
                            if (moduleState11.c instanceof ServerboundMovePlayerPacket) break block14;
                            moduleState11 = moduleState112;
                            object = callSite;
                            if (l <= 0L) break block15;
                            if (object != 0) break block13;
                        }
                        if (!(moduleState11.c instanceof ServerboundPaddleBoatPacket)) break block16;
                    }
                    moduleState11 = moduleState112;
                }
                object = 0;
            }
            moduleState11.a(new Object[object]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Vec3 c(Object[] var1_1) {
        block89: {
            block88: {
                block87: {
                    block86: {
                        block85: {
                            block94: {
                                block84: {
                                    block93: {
                                        block83: {
                                            block92: {
                                                block82: {
                                                    block91: {
                                                        block81: {
                                                            var3_2 = (Long)var1_1[0];
                                                            var2_3 = ((Float)var1_1[1]).floatValue();
                                                            v0 = var3_2 = PacketHelper9.s ^ var3_2;
                                                            var5_4 = v0 ^ 54191378581828L;
                                                            var7_5 = v0 ^ 57931512600264L;
                                                            var9_6 = ZkmStringPool.a("r", (long)-6635143399305339971L, (long)var3_2);
                                                            try {
                                                                if (!(PacketHelper9.l.player.input.getMoveVector().y > 0.0f)) break block81;
                                                            }
                                                            catch (RuntimeException v1) {
                                                                throw ZkmStringPool.a("r", (Object)v1, (long)-6642115615423368457L, (long)var3_2);
                                                            }
                                                            v2 = true;
                                                            break block91;
                                                        }
                                                        v2 = false;
                                                    }
                                                    var10_7 = v2;
                                                    try {
                                                        if (!(PacketHelper9.l.player.input.getMoveVector().y < 0.0f)) break block82;
                                                    }
                                                    catch (RuntimeException v3) {
                                                        throw ZkmStringPool.a("r", (Object)v3, (long)-6642115615423368457L, (long)var3_2);
                                                    }
                                                    v4 = true;
                                                    break block92;
                                                }
                                                v4 = false;
                                            }
                                            var11_8 = v4;
                                            try {
                                                if (!(PacketHelper9.l.player.input.getMoveVector().x < 0.0f)) break block83;
                                            }
                                            catch (RuntimeException v5) {
                                                throw ZkmStringPool.a("r", (Object)v5, (long)-6642115615423368457L, (long)var3_2);
                                            }
                                            v6 = true;
                                            break block93;
                                        }
                                        v6 = false;
                                    }
                                    var12_9 = v6;
                                    try {
                                        if (!(PacketHelper9.l.player.input.getMoveVector().x > 0.0f)) break block84;
                                    }
                                    catch (RuntimeException v7) {
                                        throw ZkmStringPool.a("r", (Object)v7, (long)-6642115615423368457L, (long)var3_2);
                                    }
                                    v8 = true;
                                    break block94;
                                }
                                v8 = false;
                            }
                            var13_10 = v8;
                            v9 = new Object[1];
                            v9[0] = var7_5;
                            var14_11 = this.a.C.a(new Object[0]).d(v9);
                            var15_12 = PacketHelper9.l.player.input.keyPresses.jump();
                            try {
                                v10 = var10_7;
                            }
                            catch (RuntimeException v11) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v11, (long)-6642115615423368457L, (long)var3_2);
                                }
                                catch (RuntimeException v12) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v12, (long)-6642115615423368457L, (long)var3_2);
                                    }
                                    catch (RuntimeException v13) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v13, (long)-6642115615423368457L, (long)var3_2);
                                        }
                                        catch (RuntimeException v14) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v14, (long)-6642115615423368457L, (long)var3_2);
                                            }
                                            catch (RuntimeException v15) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v15, (long)-6642115615423368457L, (long)var3_2);
                                                }
                                                catch (RuntimeException v16) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v16, (long)-6642115615423368457L, (long)var3_2);
                                                    }
                                                    catch (RuntimeException v17) {
                                                        throw ZkmStringPool.a("r", (Object)v17, (long)-6642115615423368457L, (long)var3_2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (v10) ** GOTO lbl-1000
                                if (var11_8) ** GOTO lbl-1000
                            }
                            if (var13_10) ** GOTO lbl-1000
                            v18 = var12_9;
                            if (v18) lbl-1000:
                            // 4 sources

                            {
                                v19 = true;
                            } else {
                                v19 = false;
                            }
                            var16_13 = v19;
                            try {
                                v20 = var15_12;
                            }
                            catch (RuntimeException v21) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v21, (long)-6642115615423368457L, (long)var3_2);
                                }
                                catch (RuntimeException v22) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v22, (long)-6642115615423368457L, (long)var3_2);
                                    }
                                    catch (RuntimeException v23) {
                                        throw ZkmStringPool.a("r", (Object)v23, (long)-6642115615423368457L, (long)var3_2);
                                    }
                                }
                            }
                            {
                                if (v20) ** GOTO lbl-1000
                                v24 = var14_11;
                            }
                            if (v24) lbl-1000:
                            // 2 sources

                            {
                                v25 = true;
                            } else {
                                v25 = false;
                            }
                            var17_14 = v25;
                            var18_15 = 0.0;
                            var20_16 = 0.0;
                            var22_17 = 0.0;
                            var24_18 = this.a.K.a(new Object[0]) * 19.99;
                            var26_19 = this.a.L.a(new Object[0]) * 19.99;
                            try {
                                v26 = new Object[1];
                                v26[0] = var7_5;
                                if (!this.a.M.a(new Object[0]).d(v26)) break block85;
                            }
                            catch (RuntimeException v27) {
                                throw ZkmStringPool.a("r", (Object)v27, (long)-6642115615423368457L, (long)var3_2);
                            }
                            var24_18 *= 1.0 - this.a.N.a(new Object[0]);
                            var26_19 *= 1.0 - this.a.N.a(new Object[0]);
                        }
                        try {
                            try {
                                if (!var17_14) break block86;
                            }
                            catch (RuntimeException v28) {
                                throw ZkmStringPool.a("r", (Object)v28, (long)-6642115615423368457L, (long)var3_2);
                            }
                        }
                        catch (RuntimeException v29) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v29, (long)-6642115615423368457L, (long)var3_2);
                            }
                            catch (RuntimeException v30) {
                                throw ZkmStringPool.a("r", (Object)v30, (long)-6642115615423368457L, (long)var3_2);
                            }
                        }
                        {
                            v31 = var16_13;
                        }
                        if (v31) {
                            var24_18 /= PacketHelper9.b;
                            var26_19 /= PacketHelper9.b;
                        }
                    }
                    try {
                        if (!var16_13) break block87;
                    }
                    catch (RuntimeException v32) {
                        throw ZkmStringPool.a("r", (Object)v32, (long)-6642115615423368457L, (long)var3_2);
                    }
                    v33 = new Object[6];
                    v33[5] = var5_4;
                    v33[4] = var13_10;
                    v33[3] = var12_9;
                    v33[2] = var11_8;
                    v33[1] = var10_7;
                    v33[0] = Float.valueOf(var2_3);
                    var28_20 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)-6653494260333056901L, (long)var3_2);
                    var29_22 = -((float)Math.toRadians(Mth.wrapDegrees((float)var28_20)));
                    var18_15 = var24_18 * (double)Mth.sin((double)var29_22);
                    var20_16 = var24_18 * (double)Mth.cos((double)var29_22);
                }
                try {
                    if (!var15_12) break block88;
                }
                catch (RuntimeException v34) {
                    throw ZkmStringPool.a("r", (Object)v34, (long)-6642115615423368457L, (long)var3_2);
                }
                var22_17 += var26_19;
            }
            if (var14_11) {
                var22_17 -= var26_19;
            }
            var28_21 = new Vec3(var18_15, var22_17, var20_16);
            try {
                v35 = this.a.P.a();
            }
            catch (RuntimeException v36) {
                try {
                    throw ZkmStringPool.a("r", (Object)v36, (long)-6642115615423368457L, (long)var3_2);
                }
                catch (RuntimeException v37) {
                    throw ZkmStringPool.a("r", (Object)v37, (long)-6642115615423368457L, (long)var3_2);
                }
            }
            {
                if (v35 == false) return var28_21;
            }
            v38 = PacketHelper9.l.level.dimension().identifier().getPath().equals("the_nether");
            try {
                try {
                    if (!v38) break block89;
                }
                catch (RuntimeException v39) {
                    throw ZkmStringPool.a("r", (Object)v39, (long)-6642115615423368457L, (long)var3_2);
                }
            }
            catch (RuntimeException v40) {
                try {
                    throw ZkmStringPool.a("r", (Object)v40, (long)-6642115615423368457L, (long)var3_2);
                }
                catch (RuntimeException v41) {
                    throw ZkmStringPool.a("r", (Object)v41, (long)-6642115615423368457L, (long)var3_2);
                }
            }
            {
                cfr_temp_0 = PacketHelper9.l.player.getY() + var28_21.y - 125.0;
                if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) break block89;
            }
            var28_21 = new Vec3(var28_21.x, 125.0 - PacketHelper9.l.player.getY(), var28_21.z);
            try {
                v42 = PacketHelper9.l.player;
            }
            catch (RuntimeException v43) {
                try {
                    throw ZkmStringPool.a("r", (Object)v43, (long)-6642115615423368457L, (long)var3_2);
                }
                catch (RuntimeException v44) {
                    throw ZkmStringPool.a("r", (Object)v44, (long)-6642115615423368457L, (long)var3_2);
                }
            }
            {
                if (!(v42.getY() + var28_21.y > 125.0)) break block89;
                throw new RuntimeException("Cannot move in nether roof");
            }
        }
        var29_23 = this.c.getBoundingBox();
        var30_24 = var29_23.move(var28_21);
        try {
            if (PacketHelper9.l.level.noCollision(var30_24)) {
                return var28_21;
            }
        }
        catch (RuntimeException v45) {
            throw ZkmStringPool.a("r", (Object)v45, (long)-6642115615423368457L, (long)var3_2);
        }
        var31_25 = 0.9;
        while (var31_25 > 0.1) {
            var30_24 = var29_23.move(var28_21.scale(var31_25));
            try {
                try {
                    if (PacketHelper9.l.level.noCollision(var30_24)) {
                        return var28_21.scale(var31_25);
                    }
                }
                catch (RuntimeException v46) {
                    throw ZkmStringPool.a("r", (Object)v46, (long)-6642115615423368457L, (long)var3_2);
                }
            }
            catch (RuntimeException v47) {
                throw ZkmStringPool.a("r", (Object)v47, (long)-6642115615423368457L, (long)var3_2);
            }
            var31_25 -= 0.1;
        }
        return var28_21;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] var1_1) {
        block41: {
            block42: {
                block39: {
                    block40: {
                        block37: {
                            block38: {
                                block35: {
                                    block36: {
                                        block33: {
                                            block34: {
                                                block31: {
                                                    block32: {
                                                        var6_2 = ((Float)var1_1[0]).floatValue();
                                                        var4_3 = (Boolean)var1_1[1];
                                                        var5_4 = ((Boolean)var1_1[2]).booleanValue();
                                                        var3_5 = ((Boolean)var1_1[3]).booleanValue();
                                                        var2_6 = ((Boolean)var1_1[4]).booleanValue();
                                                        var7_7 = (Long)var1_1[5];
                                                        var7_7 = PacketHelper9.s ^ var7_7;
                                                        var10_8 = var6_2;
                                                        var9_9 = ZkmStringPool.a("r", (long)-2395566218915158377L, (long)var7_7);
                                                        try {
                                                            v0 = var2_6;
                                                            if (var9_9 != false) break block31;
                                                        }
                                                        catch (RuntimeException v1) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v1, (long)-2380022631591112739L, (long)var7_7);
                                                            }
                                                            catch (RuntimeException v2) {
                                                                throw ZkmStringPool.a("r", (Object)v2, (long)-2380022631591112739L, (long)var7_7);
                                                            }
                                                        }
                                                        {
                                                            if (v0 == 0) break block32;
                                                        }
                                                        v0 = -1;
                                                        break block33;
                                                    }
                                                    v0 = var3_5;
                                                }
                                                try {
                                                    if (var9_9 != false) break block33;
                                                    if (v0 == 0) break block34;
                                                }
                                                catch (RuntimeException v3) {
                                                    throw ZkmStringPool.a("r", (Object)v3, (long)-2380022631591112739L, (long)var7_7);
                                                }
                                                v0 = 1;
                                                break block33;
                                            }
                                            v0 = 0;
                                        }
                                        var11_10 = v0;
                                        try {
                                            v4 = var5_4;
                                            if (var9_9 != false) break block35;
                                        }
                                        catch (RuntimeException v5) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v5, (long)-2380022631591112739L, (long)var7_7);
                                            }
                                            catch (RuntimeException v6) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v6, (long)-2380022631591112739L, (long)var7_7);
                                                }
                                                catch (RuntimeException v7) {
                                                    throw ZkmStringPool.a("r", (Object)v7, (long)-2380022631591112739L, (long)var7_7);
                                                }
                                            }
                                        }
                                        {
                                            if (v4 == 0) break block36;
                                            v4 = var11_10;
                                            v8 = var9_9;
                                            if (var7_7 <= 0L) ** GOTO lbl62
                                            if (v8 != false) break block35;
                                        }
                                        if (v4 == 0) {
                                            var10_8 += 180.0f;
                                        }
                                    }
                                    v4 = var3_5;
                                }
                                try {
                                    v8 = var9_9;
lbl62:
                                    // 2 sources

                                    if (v8 != false) break block37;
                                }
                                catch (RuntimeException v9) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v9, (long)-2380022631591112739L, (long)var7_7);
                                    }
                                    catch (RuntimeException v10) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v10, (long)-2380022631591112739L, (long)var7_7);
                                        }
                                        catch (RuntimeException v11) {
                                            throw ZkmStringPool.a("r", (Object)v11, (long)-2380022631591112739L, (long)var7_7);
                                        }
                                    }
                                }
                                {
                                    if (v4 != 0) break block38;
                                    v4 = var2_6;
                                    v12 = var9_9;
                                    if (var7_7 <= 0L) ** GOTO lbl84
                                    if (v12 != false) break block37;
                                }
                                if (v4 == 0) break block41;
                            }
                            v4 = (int)var4_3;
                        }
                        try {
                            if (var7_7 <= 0L) break block39;
                            v12 = var9_9;
lbl84:
                            // 2 sources

                            if (v12 != false) break block39;
                        }
                        catch (RuntimeException v13) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v13, (long)-2380022631591112739L, (long)var7_7);
                            }
                            catch (RuntimeException v14) {
                                throw ZkmStringPool.a("r", (Object)v14, (long)-2380022631591112739L, (long)var7_7);
                            }
                        }
                        {
                            if (v4 == 0) break block40;
                        }
                        v15 = 45.0f;
                        break block42;
                    }
                    v4 = var5_4;
                }
                try {
                    v15 = v4 != 0 ? 135.0f : 90.0f;
                }
                catch (RuntimeException v16) {
                    throw ZkmStringPool.a("r", (Object)v16, (long)-2380022631591112739L, (long)var7_7);
                }
            }
            var12_11 = v15;
            var10_8 += (float)var11_10 * var12_11;
        }
        return var10_8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$pathFind$0(Entity entity) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = s ^ 0x2926AD33088EL;
            callSite = ZkmStringPool.a("r", (long)-5120417411359224252L, (long)l);
            try {
                bl = entity instanceof AbstractBoat;
                if (callSite == false) break block7;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5097099389421655962L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-5097099389421655962L, (long)l);
                }
            }
            {
                if (bl) return false;
            }
            bl = entity instanceof EndCrystal;
        }
        try {
            if (callSite == false) return bl;
            if (bl) return false;
            return true;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5097099389421655962L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        s = 53075710358638L;
        v = new HashMap(13);
        long l = s ^ 0x3DD00AE98AC0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2610399860150021928L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                w = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                b = Math.sqrt(2.0);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

