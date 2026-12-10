/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.addon.Addon;
import dev.boze.api.utility.config.Serializable;

public interface IJson {
    public boolean saveObject(Addon var1, String var2, Serializable var3);

    public Serializable loadObject(Addon var1, String var2, Serializable var3);
}

