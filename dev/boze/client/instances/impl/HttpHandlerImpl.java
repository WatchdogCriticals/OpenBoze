/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 */
package dev.boze.client.instances.impl;

import com.mojang.datafixers.util.Pair;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ClientHelper17;
import dev.boze.client.utils.NetworkHelper;
import dev.boze.client.utils.XstsTokenNetworkHelper;
import dev.boze.client.utils.state.StringState10;
import java.io.OutputStream;
import java.lang.invoke.CallSite;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class HttpHandlerImpl
implements HttpHandler {
    private static final long a = 39348007523854L;
    private static final Map d = new HashMap(13);
    private static final long e;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void handle(HttpExchange var1_1) {
        block28: {
            block29: {
                v0 = var2_2 = HttpHandlerImpl.a ^ 111103314143433L;
                var4_3 = v0 ^ 86162383207745L;
                var6_4 = v0 ^ 95084485026663L;
                var8_5 = v0 ^ 23984438555927L;
                var10_6 = v0 ^ 30474339764182L;
                var12_7 = ZkmStringPool.a("r", (long)8681491399321065646L, (long)var2_2);
                
                if (!var1_1.getRequestMethod().equals("GET")) break block28;
            
                v2 = new Object[2];
                v2[1] = ZkmStringPool.a("\u00fd", (Object)var1_1.getRequestURI(), (long)8755230859140647582L, (long)var2_2);
                v2[0] = var6_4;
                var13_8 = XstsTokenNetworkHelper.a(v2);
                var14_9 = false;
                var15_10 = null;
                for (Pair var17_12 : var13_8) {
                    
                    
                    v3 = ((String)var17_12.getFirst()).equals("code");
                
                    if (v3) {
                    }
                    ** GOTO lbl-1000
                
                    v6 = new Object[2];
                    v6[1] = (String)var17_12.getSecond();
                    v6[0] = var8_5;
                    this.a(v6);
                    var14_9 = true;
                    
                    break;
                
lbl-1000:
                    // 1 sources

                    {
                        v9 = ((String)var17_12.getFirst()).equals("error_description");
                    }
                    
                    if (!v9) continue;
                    v10 = (String)var17_12.getSecond();
                
                    var15_10 = v10;
                }
                
                if (!var14_9) {
                }
                ** GOTO lbl85
            
                {
                    v14 = Bootstrap.a;
                    v15 = "Microsoft authorization failed: {}";
                    v16 = var15_10 == null ? "No authorization code returned" : var15_10;
                }
                
                v14.error(v15, (Object)v16);
            
                {
                    if (XstsTokenNetworkHelper.b == null) break block29;
                }
                XstsTokenNetworkHelper.b.accept(null);
            }
            v19 = new Object[3];
            v19[2] = var4_3;
            v19[1] = "Authentication failed";
            v19[0] = var1_1;
            this.b(v19);
            
            break block28;
lbl85:
            // 1 sources

            v20 = new Object[3];
            v20[2] = var4_3;
            v20[1] = "Please close this page";
            v20[0] = var1_1;
            this.b(v20);
        
        }
        v22 = new Object[1];
        v22[0] = var10_6;
        XstsTokenNetworkHelper.c(v22);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        Object object;
        block5: {
            Object object2;
            block6: {
                long l = (Long)objectArray[0];
                String string = (String)objectArray[1];
                long l2 = l = a ^ l;
                long l3 = l2 ^ 0xA5B0B29BB1CL;
                long l4 = l2 ^ 0x3DB985D71C46L;
                long l5 = l2 ^ 0x67C33AD57023L;
                long l6 = l2 ^ 0x7D6EB0D33F74L;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = "https://login.live.com/oauth20_token.srf";
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "client_id=2cd47301-d033-4784-8f9c-a616ff9070ec&code=" + string + "&grant_type=authorization_code&redirect_uri=http://127.0.0.1:30222";
                objectArray3[0] = l3;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l6;
                objectArray4[0] = StringState10.class;
                object2 = NetworkHelper.b(objectArray2).d(objectArray3).a(objectArray4);
                CallSite callSite = ZkmStringPool.a("r", (long)1973681058685025207L, (long)l);
                
                object = object2;
                if (callSite != false) break block5;
            
                {
                    if (((ClientHelper17)object).a()) break block6;
                }
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l5;
                objectArray5[1] = object2;
                objectArray5[0] = "authorization code exchange";
                XstsTokenNetworkHelper.d(objectArray5);
                XstsTokenNetworkHelper.b.accept(null);
                return;
            }
            object = ((ClientHelper17)object2).bX();
        }
        StringState10 stringState10 = (StringState10)object;
        XstsTokenNetworkHelper.b.accept(stringState10.b);
    }

    private void b(Object[] objectArray) {
        HttpExchange httpExchange = (HttpExchange)objectArray[0];
        String string = (String)objectArray[1];
        ((Long)objectArray[2]).longValue();
        OutputStream outputStream = httpExchange.getResponseBody();
        httpExchange.sendResponseHeaders((int)e, string.length());
        outputStream.write(string.getBytes(StandardCharsets.UTF_8));
        outputStream.flush();
        outputStream.close();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x6727798C26DFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -16105615644805605L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

