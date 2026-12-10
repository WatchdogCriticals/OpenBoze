/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.offline;

import java.net.spi.InetAddressResolver;
import java.net.spi.InetAddressResolverProvider;
import java.util.Locale;

public final class OfflineGuard
extends InetAddressResolverProvider {
    private static final String[] BLOCKED_SUFFIXES = new String[]{"boze.dev", "boze.gg"};

    @Override
    public InetAddressResolver get(InetAddressResolverProvider.Configuration configuration) {
        InetAddressResolver inetAddressResolver = configuration.builtinResolver();
        return new /* Unavailable Anonymous Inner Class!! */;
    }

    @Override
    public String name() {
        return "boze-offline";
    }

    private static boolean isBlocked(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        if (string2.endsWith(".")) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        for (String string3 : BLOCKED_SUFFIXES) {
            if (!string2.equals(string3) && !string2.endsWith("." + string3)) continue;
            return true;
        }
        return false;
    }
}

