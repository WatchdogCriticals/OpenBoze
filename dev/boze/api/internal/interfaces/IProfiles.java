/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.ProfileHelper$ProfileCategory;

public interface IProfiles {
    public String getSelectedProfile(ProfileHelper.ProfileCategory var1);

    public String[] getAvailableProfiles(ProfileHelper.ProfileCategory var1);
}

