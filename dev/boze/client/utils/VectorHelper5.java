/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.gui.components.ClientComponent87;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class VectorHelper5 {
    public static BlockHitResult a(Object[] objectArray) {
        Vec3 vec3;
        ArrayList arrayList = (ArrayList)objectArray[0];
        Vec3 vec32 = vec3 = ClientComponent87.a(new Object[0]);
        return arrayList.stream().min(Comparator.comparingDouble(blockHitResult -> blockHitResult.getLocation().distanceTo(vec32))).orElse(null);
    }
}

