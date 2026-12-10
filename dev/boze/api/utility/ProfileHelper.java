/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility;

import dev.boze.api.internal.Instances;
import dev.boze.api.utility.ProfileHelper$ProfileCategory;

public final class ProfileHelper {
    public static String getSelectedProfile(ProfileHelper$ProfileCategory profileHelper$ProfileCategory) {
        return Instances.getProfiles().getSelectedProfile(profileHelper$ProfileCategory);
    }

    public static String[] getAvailableProfiles(ProfileHelper$ProfileCategory profileHelper$ProfileCategory) {
        return Instances.getProfiles().getAvailableProfiles(profileHelper$ProfileCategory);
    }
}

