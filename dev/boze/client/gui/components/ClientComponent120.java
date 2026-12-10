/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.inventory.ContainerInput
 */
package dev.boze.client.gui.components;

import dev.boze.client.utils.EntityHelper14;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.world.inventory.ContainerInput;

public class ClientComponent120
implements MinecraftAccessor {
    public static final EntityHelper14 a = new EntityHelper14();

    public static EntityHelper14 a(Object[] objectArray) {
        ClientComponent120.a.a = ContainerInput.PICKUP;
        ClientComponent120.a.b = true;
        return a;
    }

    public static EntityHelper14 b(Object[] objectArray) {
        ClientComponent120.a.a = ContainerInput.SWAP;
        ClientComponent120.a.b = true;
        return a;
    }

    public static EntityHelper14 c(Object[] objectArray) {
        ClientComponent120.a.a = ContainerInput.PICKUP;
        return a;
    }

    public static EntityHelper14 d(Object[] objectArray) {
        ClientComponent120.a.a = ContainerInput.QUICK_MOVE;
        return a;
    }

    public static EntityHelper14 e(Object[] objectArray) {
        ClientComponent120.a.a = ContainerInput.THROW;
        ClientComponent120.a.e = 1;
        return a;
    }
}

