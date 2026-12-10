/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.client.module;

import dev.boze.api.utility.input.Bind;
import java.util.List;

public interface BaseModule {
    public String getName();

    public String getDescription();

    public void setDescription(String var1);

    public String getTitle();

    public void setTitle(String var1);

    public boolean getState();

    public boolean setState(boolean var1);

    public void onEnable();

    public void onDisable();

    public Bind getBind();

    public void setBind(Bind var1);

    public String getArrayListInfo();

    public boolean isVisible();

    public void setVisible(boolean var1);

    public boolean shouldNotify();

    public void setNotify(boolean var1);

    public boolean isOnlyWhileHolding();

    public void setOnlyWhileHolding(boolean var1);

    public List getOptions();
}

