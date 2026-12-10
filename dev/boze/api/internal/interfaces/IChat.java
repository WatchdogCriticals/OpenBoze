/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.render.ClientColor;

public interface IChat {
    public void sendMsg(String var1, String var2);

    public void sendWarning(String var1, String var2);

    public void sendError(String var1, String var2);

    public void sendMsg(String var1, ClientColor var2, String var3, String var4);

    public void sendWarning(String var1, ClientColor var2, String var3, String var4);

    public void sendError(String var1, ClientColor var2, String var3, String var4);

    public String getCommandPrefix();
}

