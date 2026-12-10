/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.LivingEntity
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IAutoCrystal;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;

public class AutoCrystalImpl
implements IAutoCrystal {
    private static final long a = 40547949417591L;

    @Override
    public BlockPos getPos() {
        long l = a ^ 0x43F881A05F65L;
        long l2 = l ^ 0x100301D24FEBL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.ah, (Object)objectArray, (long)5715954990152864839L, (long)l);
    }

    @Override
    public LivingEntity getTarget() {
        long l = a ^ 0x56DB962BD070L;
        return ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.ah, (Object)new Object[0], (long)-4515226405167429257L, (long)l);
    }

    @Override
    public double getDamage() {
        long l = a ^ 0x1226ECD55440L;
        return (double)ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.ah, (Object)new Object[0], (long)4961497326902098456L, (long)l);
    }

    @Override
    public float getCPS() {
        long l = a ^ 0x7E83FD1F221DL;
        long l2 = l ^ 0x61BEFC95744FL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return (float)ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.ah, (Object)objectArray, (long)3603939825639015375L, (long)l);
    }

    @Override
    public float getMainCycleMs() {
        long l;
        long l2 = l = a ^ 0x5AE522A8989EL;
        long l3 = l2 ^ 0x74F60BB51439L;
        long l4 = l2 ^ 0x7E09A8A2C166L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        return (float)(ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.ah, (Object)objectArray, (long)-8568461435652376598L, (long)l) + ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.ah, (Object)objectArray2, (long)-8617956865738216565L, (long)l));
    }

    @Override
    public float getAttackCycleMs() {
        long l = a ^ 0x1EAC3F47C51L;
        return (float)((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)7868750967033067605L, (long)l))).c.a;
    }
}

