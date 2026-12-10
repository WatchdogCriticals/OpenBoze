/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.data;

import dev.boze.client.enums.FocusedDistractedMode;
import dev.boze.client.enums.VanillaDynamicMode;

public class ClientData {
    public static final int[] a;
    public static final int[] b;

    static {
        b = new int[FocusedDistractedMode.values().length];
        try {
            ClientData.b[FocusedDistractedMode.FOCUSED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData.b[FocusedDistractedMode.DISTRACTED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData.b[FocusedDistractedMode.FATIGUED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData.b[FocusedDistractedMode.RECOVERING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData.b[FocusedDistractedMode.ERRATIC.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        a = new int[VanillaDynamicMode.values().length];
        try {
            ClientData.a[VanillaDynamicMode.Normal.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ClientData.a[VanillaDynamicMode.Dynamic.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

