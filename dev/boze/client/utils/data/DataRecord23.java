/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils.data;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BomberMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent89;
import dev.boze.client.gui.components.ClientComponent96;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.BlockHelper5;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class DataRecord23
extends Record {
    public final BlockPos f;
    private final boolean a;
    private static final long b = 33236305152171L;

    public DataRecord23(BlockPos blockPos, boolean bl) {
        this.f = blockPos;
        this.a = bl;
    }

    public BlockHelper5 a() {
        long l = b ^ 0x5D322344ECBBL;
        long l2 = l ^ 0x46D80B1099C1L;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        return new BlockHelper5(this.f, (Direction)ZkmStringPool.a("\u00fd", (Object)this, (long)6999177745104441054L, (long)l), n, BomberMode.Auto, n2, n3);
    }

    public BlockHelper5 a(Function function) {
        long l = b ^ 0x5E7AEDE80751L;
        long l2 = l ^ 0xC5C781F8310L;
        return new BlockHelper5(this.f, l2, (Direction)ZkmStringPool.a("\u00fd", (Object)this, (long)-8446483114910685900L, (long)l), BomberMode.Auto, function);
    }

    public BlockHelper5 a(BomberMode bomberMode, Function function) {
        long l = b ^ 0x676FA35C07CDL;
        long l2 = l ^ 0x354936AB838CL;
        return new BlockHelper5(this.f, l2, (Direction)ZkmStringPool.a("\u00fd", (Object)this, (long)-8479106779406539352L, (long)l), bomberMode, function);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Direction a() {
        Direction direction;
        long l;
        long l2 = l = b ^ 0x7847DA06282BL;
        long l3 = l2 ^ 0x1E4AE2A5CF0FL;
        long l4 = l2 ^ 0x1E4AE2A5CF0FL;
        CallSite callSite = ZkmStringPool.a("r", (long)-6539804548063658405L, (long)l);
        if (AutoMine.x.D.h.a() == false) return Direction.UP;
        Direction direction2 = null;
        double d = Double.MAX_VALUE;
        for (Direction direction3 : Direction.values()) {
            block21: {
                block20: {
                    NCPGrimMode4 nCPGrimMode4;
                    Enum enum_;
                    
                    
                    enum_ = AutoMine.x.D.a.a();
                    nCPGrimMode4 = NCPGrimMode4.Grim;
                
                
                    {
                        if (enum_ != nCPGrimMode4) break block20;
                        Object[] objectArray = new Object[4];
                        objectArray[3] = true;
                        objectArray[2] = direction3;
                        objectArray[1] = l4;
                        objectArray[0] = this.f;
                        if (ClientComponent96.a.l(objectArray)) break block21;
                    }
                }
                
                if (AutoMine.x.D.a.a() != NCPGrimMode4.NCP) continue;
                Object[] objectArray = new Object[4];
                objectArray[3] = true;
                objectArray[2] = direction3;
                objectArray[1] = l3;
                objectArray[0] = this.f;
                if (!ClientComponent89.a.l(objectArray)) continue;
            
            }
            double d2 = Vec3.atCenterOf((Vec3i)this.f).add(Vec3.atLowerCornerOf((Vec3i)direction3.getUnitVec3i()).scale(0.5)).distanceToSqr(MinecraftAccessor.l.player.position());
            
            if (!(d2 < d)) continue;
        
            direction2 = direction3;
            d = d2;
        }
        
        direction = direction2;
    
        {
            if (direction == null) return Direction.UP;
            return direction2;
        }
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DataRecord23.class, "f;a", "f", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DataRecord23.class, "f;a", "f", "a"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DataRecord23.class, "f;a", "f", "a"}, this, object);
    }

    public BlockPos f() {
        return this.f;
    }
}

