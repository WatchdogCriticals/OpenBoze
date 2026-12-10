/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint
 */
package dev.boze.offline;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import java.util.Locale;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class NetworkGuard
implements PreLaunchEntrypoint {
    private static final String[] BLOCKED_SUFFIXES = new String[]{"boze.dev", "boze.gg"};

    public void onPreLaunch() {
        try {
            ProxySelector.setDefault(new BlockingSelector());
            System.out.println("[boze-offline] network guard installed (blocking " + String.join((CharSequence)", ", BLOCKED_SUFFIXES) + ")");
        }
        catch (Throwable throwable) {
            System.out.println("[boze-offline] network guard failed: " + String.valueOf(throwable));
        }
    }

    public static boolean isBlocked(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        for (String string3 : BLOCKED_SUFFIXES) {
            if (!string2.equals(string3) && !string2.endsWith("." + string3)) continue;
            return true;
        }
        return false;
    }

    public static final class BlockingSelector
    extends ProxySelector {
        private static final List<Proxy> DEAD = List.of(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", 1)));

        @Override
        public List<Proxy> select(URI uRI) {
            if (uRI != null && NetworkGuard.isBlocked(uRI.getHost())) {
                System.out.println("[boze-offline] blocked " + String.valueOf(uRI));
                return DEAD;
            }
            return List.of(Proxy.NO_PROXY);
        }

        @Override
        public void connectFailed(URI uRI, SocketAddress socketAddress, IOException iOException) {
        }
    }
}

