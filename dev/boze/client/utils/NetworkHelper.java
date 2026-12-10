/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 */
package dev.boze.client.utils;

import com.google.gson.Gson;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GETPostMode;
import dev.boze.client.utils.BozeNetworkHelper;
import java.net.http.HttpClient;

public class NetworkHelper {
    public static final HttpClient a;
    public static final Gson b;
    private static final long c;

    public static BozeNetworkHelper a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x1EC03749189CL;
        return new BozeNetworkHelper(GETPostMode.GET, string, l2);
    }

    public static BozeNetworkHelper b(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x57DC440D77CBL;
        return new BozeNetworkHelper(GETPostMode.POST, string, l2);
    }

    static {
        c = 19786483884754L;
        long l = c ^ 0x7EB9AA04E3E1L;
        a = ZkmStringPool.a("r", (long)403892339729326891L, (long)l);
        b = new Gson();
    }
}

