/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.DistanceAngleMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent126;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent87;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent96;
import dev.boze.client.gui.components.ClientComponent99;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.VectorHelper5;
import dev.boze.client.utils.VectorHelper8;
import dev.boze.client.utils.access.ClientAccessor25;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent95
implements ClientAccessor25 {
    public static final ClientComponent95 a;
    private DistanceAngleMode b = null;
    private double c;
    private int d;
    private static final long f;
    private static final Map i;

    public void a(Object[] objectArray) {
        ModeOption modeOption = (ModeOption)objectArray[0];
        RangeSliderOption rangeSliderOption = (RangeSliderOption)objectArray[1];
        ValueSetting2 valueSetting2 = (ValueSetting2)objectArray[2];
        this.b = (DistanceAngleMode)modeOption.a();
        this.c = rangeSliderOption.d(new Object[0]);
        this.d = valueSetting2.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Vec3 a(Object[] objectArray) {
        Vec3 vec3;
        AABB aABB;
        block39: {
            boolean bl;
            CallSite callSite;
            long l;
            long l2;
            Vec3 vec32;
            Direction direction;
            BlockPos blockPos;
            long l3;
            block38: {
                ClientComponent11 clientComponent11;
                double d;
                Vec3 vec33;
                Vec3 vec34;
                block37: {
                    double d2;
                    double d3;
                    double d4;
                    double d5;
                    double d6;
                    Vec3 vec35;
                    l3 = (Long)objectArray[0];
                    blockPos = (BlockPos)objectArray[1];
                    direction = (Direction)objectArray[2];
                    aABB = (AABB)objectArray[3];
                    vec32 = (Vec3)objectArray[4];
                    long l4 = l3 = f ^ l3;
                    l2 = l4 ^ 0x33F91A6FED3L;
                    long l5 = l4 ^ 0x357554FFCBBBL;
                    l = l4 ^ 0x4B2C66C5287DL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)-2422776978406986208L, (long)l3);
                    bl = true;
                    vec3 = new Vec3(vec32.x, vec32.y, vec32.z);
                    Vec3 vec36 = aABB.getCenter();
                    vec34 = ClientComponent87.a(new Object[0]);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = 1.0 - GhostRotations.x.C.a(new Object[0]);
                    objectArray3[0] = vec34.distanceTo(vec3) / Math.max((double)callSite, (double)(callSite + GhostRotations.x.D.a(new Object[0])));
                    double d7 = 1.0 - ClientComponent99.a(objectArray3);
                    CallSite callSite2 = ZkmStringPool.a("r", (long)-2426062873832993648L, (long)l3);
                    try {
                        vec35 = vec3;
                        d6 = (vec36.x - vec3.x) * d7;
                        d5 = vec36.y;
                        d4 = vec3.y;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2522559731322678914L, (long)l3);
                        }
                        catch (IllegalArgumentException illegalArgumentException2) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-2522559731322678914L, (long)l3);
                        }
                    }
                    {
                        vec3 = vec35.add(d6, (d5 - d4) * (GhostRotations.x.M.a() != false ? 1.0 - d7 : 1.0) * GhostRotations.x.L.a(new Object[0]), (vec36.z - vec3.z) * d7);
                    }
                    vec33 = new Vec3(ClientComponent95.l.player.xo - ClientComponent95.l.player.getX(), ClientComponent95.l.player.yo - ClientComponent95.l.player.getY(), ClientComponent95.l.player.zo - ClientComponent95.l.player.getZ());
                    try {
                        double d8 = vec33.lengthSqr() - 0.0;
                        d3 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2522559731322678914L, (long)l3);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)-2522559731322678914L, (long)l3);
                            }
                            catch (IllegalArgumentException illegalArgumentException4) {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)-2522559731322678914L, (long)l3);
                            }
                        }
                    }
                    {
                        if (d3 <= 0) break block37;
                        d2 = GhostRotations.x.G.a() != false ? vec33.horizontalDistance() : 1.0;
                    }
                    vec3 = vec3.add(Math.sin((double)System.currentTimeMillis() * GhostRotations.x.J.a(new Object[0]) * 0.01) * d2, Math.cos((double)System.currentTimeMillis() * GhostRotations.x.K.a(new Object[0]) * 0.01) * (vec33.y + d2 * GhostRotations.x.H.a(new Object[0])), Math.sin((double)System.currentTimeMillis() * GhostRotations.x.J.a(new Object[0]) * 0.01) * d2);
                }
                vec3 = vec3.subtract(vec33.scale(GhostRotations.x.F.a(new Object[0]).doubleValue()));
                try {
                    double d9 = vec34.y() - vec32.y();
                    d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2522559731322678914L, (long)l3);
                }
                try {
                    if (d < 0) break block38;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2522559731322678914L, (long)l3);
                    }
                    catch (IllegalArgumentException illegalArgumentException5) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException5, (long)-2522559731322678914L, (long)l3);
                        }
                        catch (IllegalArgumentException illegalArgumentException6) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException6, (long)-2522559731322678914L, (long)l3);
                        }
                    }
                }
                {
                    clientComponent11 = GhostRotations.x.O != null ? GhostRotations.x.O : new ClientComponent11((Entity)ClientComponent95.l.player);
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = vec3;
                objectArray4[0] = ClientComponent95.l.player.getEyePosition();
                double d10 = (double)clientComponent11.c(new Object[]{VectorHelper.a(objectArray4)}) / 255.0;
                vec3 = vec3.add(0.0, -d10 * aABB.getYsize() * (GhostRotations.x.E.a(new Object[0]) - 1.0), 0.0);
            }
            double d = ClientComponent95.l.player.getEyePosition().distanceToSqr(vec32);
            try {
                try {
                    if (!(d <= callSite * callSite)) break block39;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2522559731322678914L, (long)l3);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2522559731322678914L, (long)l3);
                }
                catch (IllegalArgumentException illegalArgumentException7) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException7, (long)-2522559731322678914L, (long)l3);
                    }
                    catch (IllegalArgumentException illegalArgumentException8) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException8, (long)-2522559731322678914L, (long)l3);
                    }
                }
            }
            {
                if (!bl) break block39;
            }
            while (ClientComponent95.l.player.getEyePosition().distanceToSqr(vec3) > callSite * callSite) {
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = l2;
                objectArray5[2] = (double)GhostRotations.x.A.a(new Object[0]);
                objectArray5[1] = vec32.x;
                objectArray5[0] = vec3.x;
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = l2;
                objectArray6[2] = (double)GhostRotations.x.A.a(new Object[0]);
                objectArray6[1] = vec32.y;
                objectArray6[0] = vec3.y;
                Object[] objectArray7 = new Object[4];
                objectArray7[3] = l2;
                objectArray7[2] = (double)GhostRotations.x.A.a(new Object[0]);
                objectArray7[1] = vec32.z;
                objectArray7[0] = vec3.z;
                vec3 = new Vec3(ClientComponent99.b(objectArray5), ClientComponent99.b(objectArray6), ClientComponent99.b(objectArray7));
                try {
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-2522559731322678914L, (long)l3);
                }
            }
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = vec3;
            objectArray8[2] = direction;
            objectArray8[1] = l;
            objectArray8[0] = blockPos;
            if (!this.m(objectArray8)) {
                vec3 = vec32;
            }
        }
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = aABB;
        objectArray9[0] = vec3;
        return ClientComponent99.a(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public BlockHitResult b(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        GhostRotations ghostRotations;
        ArrayList arrayList = (ArrayList)objectArray[0];
        long l = (Long)objectArray[1];
        CallSite callSite = ZkmStringPool.a("r", (long)-7196235142094287131L, (long)l);
        if (this.b != DistanceAngleMode.Angle) {
            return VectorHelper5.a(new Object[]{arrayList});
        }
        BlockHitResult blockHitResult = null;
        double d = Double.MAX_VALUE;
        try {
            ghostRotations = GhostRotations.x;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7022480013502131445L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-7022480013502131445L, (long)l);
            }
        }
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)ClientComponent95.l.player) : GhostRotations.x.O;
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            BlockHitResult blockHitResult2 = (BlockHitResult)iterator.next();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = blockHitResult2.getLocation();
            objectArray2[0] = ClientComponent95.l.player.getEyePosition();
            double d2 = clientComponent11.c(new Object[]{VectorHelper.a(objectArray2)});
            try {
                if (!(d2 < d)) continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7022480013502131445L, (long)l);
            }
            blockHitResult = blockHitResult2;
            d = d2;
        }
        return blockHitResult;
    }

    @Override
    public BlockHitResult c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l ^ 0x77963E725484L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new AABB(blockPos);
        objectArray2[2] = direction;
        objectArray2[1] = blockPos;
        objectArray2[0] = l2;
        return this.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockHitResult d(Object[] objectArray) {
        Vec3 vec3;
        AABB aABB;
        long l;
        long l2;
        long l3;
        long l4;
        AABB aABB2;
        Direction direction;
        BlockPos blockPos;
        long l5;
        block17: {
            long l6;
            block16: {
                ClientComponent95 clientComponent95;
                l5 = (Long)objectArray[0];
                blockPos = (BlockPos)objectArray[1];
                direction = (Direction)objectArray[2];
                aABB2 = (AABB)objectArray[3];
                long l7 = l5 = f ^ l5;
                long l8 = l7 ^ 0x161D88D34AB3L;
                l4 = l7 ^ 0x7504D31E3A3L;
                l3 = l7 ^ 0x3A67BA62E0B7L;
                l6 = l7 ^ 0x2D6EE65D14C2L;
                l2 = l7 ^ 0xA50B4E4055EL;
                l = l7 ^ 0x768BCB700C4L;
                CallSite callSite = ZkmStringPool.a("r", (long)1610590679182035134L, (long)l5);
                try {
                    clientComponent95 = this;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l5);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)1455894140270762420L, (long)l5);
                    }
                }
                {
                    if (clientComponent95.b != DistanceAngleMode.Angle) break block16;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l8;
                objectArray2[2] = aABB2;
                objectArray2[1] = direction;
                objectArray2[0] = blockPos;
                return this.e(objectArray2);
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = this.c;
            objectArray3[2] = l6;
            objectArray3[1] = direction;
            objectArray3[0] = aABB2;
            aABB = ClientComponent126.a(objectArray3);
            vec3 = ClientComponent87.a(new Object[0]);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = aABB;
            objectArray4[0] = vec3;
            Object[] objectArray5 = new Object[5];
            objectArray5[4] = VectorHelper8.a(objectArray4);
            objectArray5[3] = aABB;
            objectArray5[2] = direction;
            objectArray5[1] = blockPos;
            objectArray5[0] = l2;
            Vec3 vec32 = this.a(objectArray5);
            try {
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = vec32;
                objectArray6[2] = direction;
                objectArray6[1] = l3;
                objectArray6[0] = blockPos;
                if (!this.m(objectArray6)) break block17;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l5);
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l;
            objectArray7[0] = blockPos;
            AABB aABB3 = ClientComponent126.d(objectArray7);
            return new BlockHitResult(vec32, direction, blockPos, aABB3.contains(vec3));
        }
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = this.d;
        objectArray8[3] = l4;
        objectArray8[2] = this.c;
        objectArray8[1] = direction;
        objectArray8[0] = aABB2;
        AABB aABB4 = this.a(objectArray8);
        Vec3 vec33 = null;
        double d = Double.MAX_VALUE;
        for (Vec3 vec34 : aABB4) {
            Object[] objectArray9 = new Object[5];
            objectArray9[4] = vec34;
            objectArray9[3] = aABB;
            objectArray9[2] = direction;
            objectArray9[1] = blockPos;
            objectArray9[0] = l2;
            Vec3 vec35 = this.a(objectArray9);
            try {
                try {
                    Object[] objectArray10 = new Object[4];
                    objectArray10[3] = vec35;
                    objectArray10[2] = direction;
                    objectArray10[1] = l3;
                    objectArray10[0] = blockPos;
                    if (!this.m(objectArray10)) {
                        continue;
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l5);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l5);
            }
            double d2 = vec35.distanceTo(vec3);
            try {
                if (!(d2 < d)) continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l5);
            }
            vec33 = vec35;
            d = d2;
        }
        if (vec33 != null) {
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = l;
            objectArray11[0] = blockPos;
            AABB aABB5 = ClientComponent126.d(objectArray11);
            return new BlockHitResult(vec33, direction, blockPos, aABB5.contains(vec3));
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private BlockHitResult e(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        ClientComponent11 clientComponent112;
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = l = f ^ l;
        long l3 = l2 ^ 0x6A56ADA16484L;
        long l4 = l2 ^ 0x57615AF26790L;
        long l5 = l2 ^ 0x406806CD93E5L;
        long l6 = l2 ^ 0x675654748279L;
        long l7 = l2 ^ 0x6A6E5C2787E3L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = this.c;
        objectArray2[2] = l5;
        objectArray2[1] = direction;
        objectArray2[0] = aABB;
        AABB aABB2 = ClientComponent126.a(objectArray2);
        Vec3 vec3 = ClientComponent87.a(new Object[0]);
        CallSite callSite = ZkmStringPool.a("r", (long)-7962756981991420007L, (long)l);
        try {
            clientComponent112 = GhostRotations.x.O;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7848915401223577965L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-7848915401223577965L, (long)l);
            }
        }
        {
            clientComponent11 = clientComponent112 != null ? GhostRotations.x.O : new ClientComponent11((Entity)ClientComponent95.l.player);
        }
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = this.d;
        objectArray3[3] = l3;
        objectArray3[2] = this.c;
        objectArray3[1] = direction;
        objectArray3[0] = aABB;
        Vec3 vec32 = this.a(objectArray3);
        Vec3 vec33 = null;
        double d = Double.MAX_VALUE;
        for (Vec3 vec34 : vec32) {
            Direction direction2;
            BlockPos blockPos2;
            ClientComponent95 clientComponent95;
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = vec34;
            objectArray4[3] = aABB2;
            objectArray4[2] = direction;
            objectArray4[1] = blockPos;
            objectArray4[0] = l6;
            Vec3 vec35 = this.a(objectArray4);
            try {
                clientComponent95 = this;
                blockPos2 = blockPos;
                direction2 = direction;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7848915401223577965L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException3) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)-7848915401223577965L, (long)l);
                }
            }
            {
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = vec35;
                objectArray5[2] = direction2;
                objectArray5[1] = l4;
                objectArray5[0] = blockPos2;
                if (!clientComponent95.m(objectArray5)) continue;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = vec35;
            objectArray6[0] = vec3;
            double d2 = clientComponent11.c(new Object[]{VectorHelper.a(objectArray6)});
            try {
                if (!(d2 < d)) continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7848915401223577965L, (long)l);
            }
            d = d2;
            vec33 = vec35;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = aABB2;
        objectArray7[0] = vec3;
        Vec3 vec36 = VectorHelper8.a(objectArray7);
        AABB aABB3 = aABB2;
        Direction direction3 = direction;
        BlockPos blockPos3 = blockPos;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = vec36;
        objectArray8[3] = aABB3;
        objectArray8[2] = direction3;
        objectArray8[1] = blockPos3;
        objectArray8[0] = l6;
        Vec3 vec37 = this.a(objectArray8);
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = vec37;
        objectArray9[2] = direction;
        objectArray9[1] = l4;
        objectArray9[0] = blockPos;
        if (this.m(objectArray9)) {
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = vec37;
            objectArray10[0] = vec3;
            Object[] objectArray11 = new Object[]{VectorHelper.a(objectArray10)};
            double d3 = clientComponent11.c(objectArray11);
            if (d3 < d) {
                vec33 = vec37;
            }
        }
        if (vec33 != null) {
            Object[] objectArray12 = new Object[2];
            objectArray12[1] = l7;
            objectArray12[0] = blockPos;
            AABB aABB4 = ClientComponent126.d(objectArray12);
            return new BlockHitResult(vec33, direction, blockPos, aABB4.contains(vec3));
        }
        return null;
    }

    @Override
    public boolean l(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        Direction direction = (Direction)objectArray[2];
        ((Boolean)objectArray[3]).booleanValue();
        long l2 = l ^ 0L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = true;
        objectArray2[2] = direction;
        objectArray2[1] = l2;
        objectArray2[0] = blockPos;
        return ClientComponent96.a.l(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean m(Object[] objectArray) {
        BlockHitResult blockHitResult;
        Direction direction;
        long l;
        block14: {
            CallSite callSite;
            BlockHitResult blockHitResult2;
            BlockPos blockPos;
            block12: {
                block13: {
                    blockPos = (BlockPos)objectArray[0];
                    l = (Long)objectArray[1];
                    direction = (Direction)objectArray[2];
                    Vec3 vec3 = (Vec3)objectArray[3];
                    long l2 = l = f ^ l;
                    long l3 = l2 ^ 0x5425A792E52L;
                    long l4 = l2 ^ 0x3FC238DAD976L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = vec3;
                    objectArray3[0] = ClientComponent95.l.player.getEyePosition();
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = true;
                    objectArray4[2] = VectorHelper.a(objectArray3);
                    objectArray4[1] = l4;
                    objectArray4[0] = (double)ZkmStringPool.a("r", (Object)objectArray2, (long)4290137260579900361L, (long)l);
                    blockHitResult2 = ClientComponent151.b(objectArray4);
                    callSite = ZkmStringPool.a("r", (long)4304830587546184057L, (long)l);
                    try {
                        blockHitResult = blockHitResult2;
                        if (callSite == false) break block12;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4113793605771490455L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException2) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)4113793605771490455L, (long)l);
                        }
                    }
                    {
                        if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                        return false;
                    }
                }
                blockHitResult = blockHitResult2;
            }
            try {
                if (callSite == false) break block14;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4113793605771490455L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException3) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)4113793605771490455L, (long)l);
                }
            }
            {
                if (!blockHitResult.getBlockPos().equals((Object)blockPos)) return false;
            }
            blockHitResult = blockHitResult2;
        }
        try {
            if (blockHitResult.getDirection() != direction) return false;
            return true;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4113793605771490455L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Vec3[] a(Object[] var1_1) {
        block9: {
            block8: {
                var7_2 = (AABB)var1_1[0];
                var8_3 = (Direction)var1_1[1];
                var2_4 = (Double)var1_1[2];
                var4_5 = (Long)var1_1[3];
                var6_6 = (Integer)var1_1[4];
                v0 = var4_5 = ClientComponent95.f ^ var4_5;
                var9_7 = v0 ^ 102285275975090L;
                var11_8 = v0 ^ 89222630292213L;
                var13_9 = ZkmStringPool.a("r", (long)4066341425229424265L, (long)var4_5);
                try {
                    cfr_temp_0 = var2_4 - 0.0;
                    v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    if (var13_9 != false) break block8;
                }
                catch (IllegalArgumentException v2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v2, (long)4180215987043006339L, (long)var4_5);
                    }
                    catch (IllegalArgumentException v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)4180215987043006339L, (long)var4_5);
                    }
                }
                {
                    if (v1 < 0) ** GOTO lbl28
                }
                cfr_temp_1 = var2_4 - 1.0;
                v1 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
            }
            try {
                if (v1 <= 0) break block9;
lbl28:
                // 2 sources

                throw new IllegalArgumentException("Scale must be between 0.0 and 1.0");
            }
            catch (IllegalArgumentException v4) {
                throw ZkmStringPool.a("r", (Object)v4, (long)4180215987043006339L, (long)var4_5);
            }
        }
        v5 = new Object[4];
        v5[3] = var2_4;
        v5[2] = var11_8;
        v5[1] = var8_3;
        v5[0] = var7_2;
        v6 = new Object[4];
        v6[3] = var6_6;
        v6[2] = var8_3;
        v6[1] = ClientComponent126.a(v5);
        v6[0] = var9_7;
        return this.b(v6);
    }

    /*
     * Exception decompiling
     */
    public Vec3[] b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [12[CASE]], but top level block is 3[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Vec3 b(Object[] objectArray) {
        Vec3 vec3;
        long l;
        AABB aABB;
        block18: {
            ClientComponent11 clientComponent11;
            ClientComponent11 clientComponent112;
            long l2 = (Long)objectArray[0];
            aABB = (AABB)objectArray[1];
            double d = (Double)objectArray[2];
            int n = (Integer)objectArray[3];
            long l3 = l2 = f ^ l2;
            long l4 = l3 ^ 0x5D17F05D48B1L;
            long l5 = l3 ^ 0x6B29917A2092L;
            l = l3 ^ 0x6311F258FBFAL;
            Vec3 vec32 = ClientComponent95.l.player.getEyePosition();
            CallSite callSite = ZkmStringPool.a("r", (long)6163703330700674893L, (long)l2);
            try {
                clientComponent112 = GhostRotations.x.O;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6278908915894393507L, (long)l2);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)6278908915894393507L, (long)l2);
                }
            }
            {
                clientComponent11 = clientComponent112 != null ? GhostRotations.x.O : new ClientComponent11((Entity)ClientComponent95.l.player);
            }
            Vec3 vec33 = null;
            double d2 = Double.MAX_VALUE;
            for (Direction direction : Direction.values()) {
                Vec3[] vec3Array;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = n;
                objectArray2[2] = direction;
                objectArray2[1] = aABB;
                objectArray2[0] = l5;
                for (Vec3 vec34 : vec3Array = this.b(objectArray2)) {
                    double d3;
                    double d4;
                    try {
                        double d5 = vec34.distanceToSqr(vec32) - d * d;
                        d4 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6278908915894393507L, (long)l2);
                    }
                    if (d4 > 0) continue;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = vec34;
                    objectArray3[0] = vec32;
                    ClientComponent11 clientComponent113 = VectorHelper.a(objectArray3);
                    try {
                        d3 = d;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6278908915894393507L, (long)l2);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)6278908915894393507L, (long)l2);
                        }
                    }
                    {
                        Object[] objectArray4 = new Object[4];
                        objectArray4[3] = false;
                        objectArray4[2] = l4;
                        objectArray4[1] = clientComponent113;
                        objectArray4[0] = d3;
                        if (!(ClientComponent94.a(objectArray4) instanceof EntityHitResult)) continue;
                    }
                    double d6 = clientComponent11.c(new Object[]{clientComponent113});
                    try {
                        if (!(d6 < d2)) continue;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6278908915894393507L, (long)l2);
                    }
                    d2 = d6;
                    vec33 = vec34;
                }
            }
            try {
                if (vec33 == null) break block18;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6278908915894393507L, (long)l2);
            }
            vec3 = vec33;
            return vec3;
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = aABB;
        vec3 = ClientComponent99.b(objectArray5);
        return vec3;
    }

    static {
        f = 135357643607444L;
        long l = f ^ 0x7485FF7B01EEL;
        i = new HashMap(13);
        ZkmStringPool.a("r", (boolean)true, (long)-3888480975039197451L, (long)l);
        a = new ClientComponent95();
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

