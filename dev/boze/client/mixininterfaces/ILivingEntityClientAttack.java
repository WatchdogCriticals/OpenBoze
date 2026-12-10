/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixininterfaces;

public interface ILivingEntityClientAttack {
    default public boolean shouldClientAttack() {
        return false;
    }
}

