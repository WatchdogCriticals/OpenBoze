/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.model.geometry.BakedQuad
 */
package dev.boze.client.instances.impl;

import dev.boze.client.gui.GuiHelper12;
import java.util.AbstractList;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import net.minecraft.client.resources.model.geometry.BakedQuad;

public final class RandomAccessImpl
extends AbstractList
implements RandomAccess {
    private final List a;
    public final GuiHelper12 b;
    private static final long c = 118855999127229L;

    public RandomAccessImpl(GuiHelper12 guiHelper12, List list) {
        GuiHelper12 guiHelper122 = guiHelper12;
        Objects.requireNonNull(guiHelper122);
        this.b = guiHelper122;
        this.a = list;
    }

    public BakedQuad a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x7FCA4E0F35F8L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = (BakedQuad)this.a.get(n);
        return this.b.a(objectArray2);
    }

    @Override
    public int size() {
        return this.a.size();
    }

    @Override
    public Object get(int n) {
        long l = c ^ 0xC7667B30719L;
        long l2 = l ^ 0x3AD551C7BE96L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = n;
        return this.a(objectArray);
    }
}

