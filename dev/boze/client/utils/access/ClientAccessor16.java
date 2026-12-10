/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils.access;

import dev.boze.client.enums.CrosshairElevatorMode;
import dev.boze.client.gui.components.ClientComponent10;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.systems.modules.Module;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public interface ClientAccessor16 {
    public Module a(Object[] var1);

    public ClientComponent10 a(Object[] var1);

    public CrosshairElevatorMode a(Object[] var1);

    default public Vec3 b(Object[] objectArray) {
        return null;
    }

    public double a(Object[] var1);

    public double b(Object[] var1);

    default public boolean g(Object[] objectArray) {
        return false;
    }

    default public boolean h(Object[] objectArray) {
        return false;
    }

    default public int a(Object[] objectArray) {
        return 0;
    }

    default public int b(Object[] objectArray) {
        return 1;
    }

    default public boolean i(Object[] objectArray) {
        return false;
    }

    default public void d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    default public void e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    default public void f(Object[] objectArray) {
        ClientComponent8 clientComponent8 = (ClientComponent8)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    default public boolean j(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return false;
    }

    default public boolean k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return false;
    }

    public void g(Object[] var1);
}

