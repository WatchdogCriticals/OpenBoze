/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.render.ClientColor;

public interface IColors {
    public ClientColor getColor(String var1);

    public ClientColor staticColor(String var1, int var2, int var3, int var4);

    public ClientColor changingColor(String var1, boolean var2, boolean var3, float var4, int[] var5);

    public ClientColor gradientColor(String var1, boolean var2, boolean var3, float var4, float var5, float var6, int[] var7);

    public ClientColor registerColor(String var1, ClientColor var2);
}

