/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.client.module.ClientModule;
import java.util.List;

public interface IModules {
    public boolean getState(String var1);

    public boolean setState(String var1, boolean var2);

    public ClientModule getClientModule(String var1);

    public List getClientModules();
}

