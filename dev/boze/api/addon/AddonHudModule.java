/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.addon;

import dev.boze.api.addon.AddonModule;
import java.util.List;

public abstract class AddonHudModule
extends AddonModule {
    public AddonHudModule(String string, String string2) {
        super(string, string2);
    }

    public abstract List getLines();

    public boolean sortByLength() {
        return false;
    }
}

