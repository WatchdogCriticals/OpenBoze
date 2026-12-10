/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.render;

import dev.boze.api.render.HudText;
import java.util.List;

public record HudLine(List texts) {
    public static HudLine of(HudText[] hudTextArray) {
        return new HudLine(List.of(hudTextArray));
    }
}

