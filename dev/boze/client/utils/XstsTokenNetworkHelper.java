/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.util.Util
 */
package dev.boze.client.utils;

import com.mojang.datafixers.util.Pair;
import com.sun.net.httpserver.HttpServer;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.HttpHandlerImpl;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.ClientHelper17;
import dev.boze.client.utils.NetworkHelper;
import dev.boze.client.utils.data.CollectionHolder;
import dev.boze.client.utils.state.LongState13;
import dev.boze.client.utils.state.StringState10;
import dev.boze.client.utils.state.StringState12;
import dev.boze.client.utils.state.StringState13;
import dev.boze.client.utils.state.StringState14;
import dev.boze.client.utils.state.StringState15;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.util.Util;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class XstsTokenNetworkHelper {
    private static volatile HttpServer a;
    public static volatile Consumer b;
    private static final long c;
    private static final Map f;

    public static String a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "https://login.live.com/oauth20_authorize.srf?client_id=2cd47301-d033-4784-8f9c-a616ff9070ec&response_type=code&redirect_uri=http://127.0.0.1:30222&scope=XboxLive.signin%20offline_access&prompt=select_account";
    }

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Consumer consumer = (Consumer)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x22D07DD72739L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l2;
        objectArray2[0] = consumer;
        XstsTokenNetworkHelper.a(objectArray2);
    }

    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Consumer consumer = (Consumer)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x24AAD3584086L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l2;
        objectArray2[0] = consumer;
        XstsTokenNetworkHelper.a(objectArray2);
    }

    public static String b(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        Consumer consumer = (Consumer)objectArray[3];
        long l2 = l = ((long)n << 48 | (long)n2 << 48 >>> 16 | (long)n3 << 32 >>> 32) ^ c;
        long l3 = l2 ^ 0x601BEFFEAB24L;
        long l4 = l2 ^ 0x31EA3985DC80L;
        
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l3;
        objectArray2[0] = consumer;
        if (!XstsTokenNetworkHelper.a(objectArray2)) {
            return null;
        }
    
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        return XstsTokenNetworkHelper.a(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static synchronized boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        long l2;
        block17: {
            boolean bl2;
            block18: {
                long l3;
                Consumer consumer;
                block15: {
                    block16: {
                        consumer = (Consumer)objectArray[0];
                        l2 = (Long)objectArray[1];
                        bl2 = (Boolean)objectArray[2];
                        long l4 = l2 = c ^ l2;
                        l3 = l4 ^ 0x3FE73CDFA4F2L;
                        l = l4 ^ 0x281D0A32E7E1L;
                        callSite = ZkmStringPool.a("r", (long)-5935881371428926133L, (long)l2);
                        
                        if (callSite != false) break block15;
                    
                        {
                            if (a == null) break block16;
                        }
                        Bootstrap.a.error("Microsoft authorization is already in progress");
                        consumer.accept(null);
                        return false;
                    }
                    b = consumer;
                }
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                bl = XstsTokenNetworkHelper.b(objectArray2);
                if (callSite != false) break block17;
            
                {
                    if (bl) break block18;
                }
                consumer.accept(null);
                b = null;
                return false;
            }
            bl = bl2;
        }
        
        if (callSite != false) return bl;
    
        {
            if (!bl) return true;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        Util.getPlatform().openUri(XstsTokenNetworkHelper.a(objectArray3));
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static StringState12 a(Object[] objectArray) {
        Object object;
        StringState13 stringState13;
        String string;
        block59: {
            Object object2;
            block60: {
                boolean bl;
                CallSite callSite;
                long l;
                long l2;
                long l3;
                long l4;
                long l5;
                block57: {
                    Object object3;
                    long l6;
                    block58: {
                        Object object4;
                        block55: {
                            Object object5;
                            block56: {
                                Object object6;
                                StringState15 stringState15;
                                long l7;
                                long l8;
                                block53: {
                                    Object object7;
                                    block54: {
                                        Object object8;
                                        block51: {
                                            Object object9;
                                            block52: {
                                                Object object10;
                                                block48: {
                                                    Object object11;
                                                    block49: {
                                                        boolean bl2;
                                                        block61: {
                                                            block50: {
                                                                String string2;
                                                                l5 = (Long)objectArray[0];
                                                                string = (String)objectArray[1];
                                                                long l9 = l5 = c ^ l5;
                                                                long l10 = l9 ^ 0x6DDDCA66DCA3L;
                                                                l4 = l9 ^ 0x278AABE97F8EL;
                                                                l3 = l9 ^ 0x132337DC14AEL;
                                                                l8 = l9 ^ 0x5A3F44987BF9L;
                                                                l7 = l9 ^ 0x40DC3961D49DL;
                                                                l2 = l9 ^ 0x45FB9A179CL;
                                                                l = l9 ^ 0x1AE8719C58CBL;
                                                                l6 = l9 ^ 0x59F9692287C0L;
                                                                Object[] objectArray2 = new Object[2];
                                                                objectArray2[1] = l8;
                                                                objectArray2[0] = "https://login.live.com/oauth20_token.srf";
                                                                Object[] objectArray3 = new Object[2];
                                                                objectArray3[1] = "client_id=2cd47301-d033-4784-8f9c-a616ff9070ec&refresh_token=" + string + "&grant_type=refresh_token&redirect_uri=http://127.0.0.1:30222";
                                                                objectArray3[0] = l10;
                                                                Object[] objectArray4 = new Object[2];
                                                                objectArray4[1] = l;
                                                                objectArray4[0] = StringState10.class;
                                                                object11 = NetworkHelper.b(objectArray2).d(objectArray3).a(objectArray4);
                                                                callSite = ZkmStringPool.a("r", (long)8997220024990637064L, (long)l5);
                                                                
                                                                object10 = object11;
                                                                if (callSite != false) break block48;
                                                            
                                                                {
                                                                    if (((ClientHelper17)object10).a()) break block49;
                                                                    Object[] objectArray5 = new Object[3];
                                                                    objectArray5[2] = l2;
                                                                    objectArray5[1] = object11;
                                                                    objectArray5[0] = "refresh token";
                                                                    XstsTokenNetworkHelper.d(objectArray5);
                                                                    if (((ClientHelper17)object11).bW() != 400) break block50;
                                                                }
                                                                
                                                                string2 = ((ClientHelper17)object11).bY();
                                                            
                                                                {
                                                                    if (string2 == null) break block50;
                                                                }
                                                                String string3 = ((ClientHelper17)object11).bY();
                                                                
                                                                if (!string3.contains("invalid_grant")) break block50;
                                                            
                                                                bl2 = true;
                                                                break block61;
                                                            }
                                                            bl2 = false;
                                                        }
                                                        boolean bl3 = bl2;
                                                        Object[] objectArray6 = new Object[2];
                                                        objectArray6[1] = bl3;
                                                        objectArray6[0] = "Microsoft refresh token request failed";
                                                        return StringState12.a(objectArray6);
                                                    }
                                                    object10 = ((ClientHelper17)object11).bX();
                                                }
                                                StringState10 stringState10 = (StringState10)object10;
                                                String string4 = stringState10.a;
                                                long cfr_ignored_0 = 0x1DD01CE2B9074486L ^ l5;
                                                string = stringState10.b;
                                                Object[] objectArray7 = new Object[2];
                                                objectArray7[1] = l8;
                                                objectArray7[0] = "https://user.auth.xboxlive.com/user/authenticate";
                                                Object[] objectArray8 = new Object[2];
                                                objectArray8[1] = l7;
                                                objectArray8[0] = "{\"Properties\":{\"AuthMethod\":\"RPS\",\"SiteName\":\"user.auth.xboxlive.com\",\"RpsTicket\":\"d=" + string4 + "\"},\"RelyingParty\":\"http://auth.xboxlive.com\",\"TokenType\":\"JWT\"}";
                                                Object[] objectArray9 = new Object[2];
                                                objectArray9[1] = l;
                                                objectArray9[0] = StringState15.class;
                                                object9 = NetworkHelper.b(objectArray7).e(objectArray8).a(objectArray9);
                                                
                                                object8 = object9;
                                                if (callSite != false) break block51;
                                            
                                                {
                                                    if (((ClientHelper17)object8).a()) break block52;
                                                }
                                                Object[] objectArray10 = new Object[3];
                                                objectArray10[2] = l2;
                                                objectArray10[1] = object9;
                                                objectArray10[0] = "Xbox user token";
                                                XstsTokenNetworkHelper.d(objectArray10);
                                                Object[] objectArray11 = new Object[2];
                                                objectArray11[1] = false;
                                                objectArray11[0] = "Xbox user authentication failed";
                                                return StringState12.a(objectArray11);
                                            }
                                            object8 = ((ClientHelper17)object9).bX();
                                        }
                                        stringState15 = (StringState15)object8;
                                        Object[] objectArray12 = new Object[2];
                                        objectArray12[1] = l8;
                                        objectArray12[0] = "https://xsts.auth.xboxlive.com/xsts/authorize";
                                        Object[] objectArray13 = new Object[2];
                                        objectArray13[1] = l7;
                                        objectArray13[0] = "{\"Properties\":{\"SandboxId\":\"RETAIL\",\"UserTokens\":[\"" + stringState15.a + "\"]},\"RelyingParty\":\"rp://api.minecraftservices.com/\",\"TokenType\":\"JWT\"}";
                                        Object[] objectArray14 = new Object[2];
                                        objectArray14[1] = l;
                                        objectArray14[0] = StringState15.class;
                                        object7 = NetworkHelper.b(objectArray12).e(objectArray13).a(objectArray14);
                                        
                                        object6 = object7;
                                        if (callSite != false) break block53;
                                    
                                        {
                                            if (((ClientHelper17)object6).a()) break block54;
                                        }
                                        Object[] objectArray15 = new Object[3];
                                        objectArray15[2] = l2;
                                        objectArray15[1] = object7;
                                        objectArray15[0] = "XSTS token";
                                        XstsTokenNetworkHelper.d(objectArray15);
                                        Object[] objectArray16 = new Object[2];
                                        objectArray16[1] = false;
                                        objectArray16[0] = "Xbox security token request failed";
                                        return StringState12.a(objectArray16);
                                    }
                                    object6 = ((ClientHelper17)object7).bX();
                                }
                                StringState15 stringState152 = (StringState15)object6;
                                Object[] objectArray17 = new Object[2];
                                objectArray17[1] = l8;
                                objectArray17[0] = "https://api.minecraftservices.com/authentication/login_with_xbox";
                                Object[] objectArray18 = new Object[2];
                                objectArray18[1] = l7;
                                objectArray18[0] = "{\"identityToken\":\"XBL3.0 x=" + stringState15.b.a[0].a + ";" + stringState152.a + "\"}";
                                Object[] objectArray19 = new Object[2];
                                objectArray19[1] = l;
                                objectArray19[0] = StringState13.class;
                                object5 = NetworkHelper.b(objectArray17).e(objectArray18).a(objectArray19);
                                
                                object4 = object5;
                                if (callSite != false) break block55;
                            
                                {
                                    if (((ClientHelper17)object4).a()) break block56;
                                }
                                Object[] objectArray20 = new Object[3];
                                objectArray20[2] = l2;
                                objectArray20[1] = object5;
                                objectArray20[0] = "Minecraft access token";
                                XstsTokenNetworkHelper.d(objectArray20);
                                Object[] objectArray21 = new Object[2];
                                objectArray21[1] = false;
                                objectArray21[0] = "Minecraft authentication failed";
                                return StringState12.a(objectArray21);
                            }
                            object4 = ((ClientHelper17)object5).bX();
                        }
                        stringState13 = (StringState13)object4;
                        Object[] objectArray22 = new Object[2];
                        objectArray22[1] = "https://api.minecraftservices.com/entitlements/mcstore";
                        objectArray22[0] = l3;
                        Object[] objectArray23 = new Object[2];
                        objectArray23[1] = stringState13.a;
                        objectArray23[0] = l4;
                        Object[] objectArray24 = new Object[2];
                        objectArray24[1] = l;
                        objectArray24[0] = LongState13.class;
                        object3 = NetworkHelper.a(objectArray22).a(objectArray23).a(objectArray24);
                        
                        bl = ((ClientHelper17)object3).a();
                        if (callSite != false) break block57;
                    
                        {
                            if (bl) break block58;
                        }
                        Object[] objectArray25 = new Object[3];
                        objectArray25[2] = l2;
                        objectArray25[1] = object3;
                        objectArray25[0] = "Minecraft ownership";
                        XstsTokenNetworkHelper.d(objectArray25);
                        Object[] objectArray26 = new Object[2];
                        objectArray26[1] = false;
                        objectArray26[0] = "Minecraft ownership request failed";
                        return StringState12.a(objectArray26);
                    }
                    
                    Object[] objectArray27 = new Object[1];
                    objectArray27[0] = l6;
                    bl = ((LongState13)((ClientHelper17)object3).bX()).a(objectArray27);
                
                }
                
                if (!bl) {
                    Object[] objectArray28 = new Object[2];
                    objectArray28[1] = false;
                    objectArray28[0] = "Microsoft account does not own Minecraft";
                    return StringState12.a(objectArray28);
                }
            
                Object[] objectArray29 = new Object[2];
                objectArray29[1] = "https://api.minecraftservices.com/minecraft/profile";
                objectArray29[0] = l3;
                Object[] objectArray30 = new Object[2];
                objectArray30[1] = stringState13.a;
                objectArray30[0] = l4;
                Object[] objectArray31 = new Object[2];
                objectArray31[1] = l;
                objectArray31[0] = StringState14.class;
                object2 = NetworkHelper.a(objectArray29).a(objectArray30).a(objectArray31);
                
                object = object2;
                if (callSite != false) break block59;
            
                {
                    if (((ClientHelper17)object).a()) break block60;
                }
                Object[] objectArray32 = new Object[3];
                objectArray32[2] = l2;
                objectArray32[1] = object2;
                objectArray32[0] = "Minecraft profile";
                XstsTokenNetworkHelper.d(objectArray32);
                Object[] objectArray33 = new Object[2];
                objectArray33[1] = false;
                objectArray33[0] = "Minecraft profile request failed";
                return StringState12.a(objectArray33);
            }
            object = ((ClientHelper17)object2).bX();
        }
        StringState14 stringState14 = (StringState14)object;
        return new StringState12(stringState13.a, string, stringState14.a, stringState14.b);
    }

    private static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = c ^ l) ^ 0xE6256488F86L;
        try {
            a = HttpServer.create(new InetSocketAddress("127.0.0.1", 30222), 0);
            a.createContext("/", new HttpHandlerImpl());
            a.setExecutor(BozeTaskHelper.a);
            a.start();
            return true;
        }
        catch (IOException iOException) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = iOException;
            CollectionHolder.a(objectArray2);
            a = null;
            return false;
        }
    }

    public static void c(Object[] objectArray) {
        HttpServer httpServer;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5770878905944649923L, (long)l);
                
                httpServer = a;
                if (callSite != false) break block2;
                if (httpServer != null) break block3;
            
                return;
            }
            httpServer = a;
        }
        httpServer.stop(0);
        a = null;
        b = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        String string;
        ClientHelper17 clientHelper17;
        String string2;
        block15: {
            String string3;
            block13: {
                block14: {
                    String string4;
                    string2 = (String)objectArray[0];
                    clientHelper17 = (ClientHelper17)objectArray[1];
                    long l = (Long)objectArray[2];
                    l = c ^ l;
                    string = clientHelper17.bY();
                    CallSite callSite = ZkmStringPool.a("r", (long)-358614132778689583L, (long)l);
                    
                    string3 = string;
                    if (callSite != false) break block13;
                
                    {
                        if (string3 == null) break block14;
                        string4 = string;
                    }
                    if (!string4.isBlank()) break block15;
                }
                string3 = "No response body";
            }
            string = string3;
        }
        Bootstrap.a.error("Microsoft auth {} failed (HTTP {}): {}", (Object)string2, (Object)clientHelper17.bW(), (Object)string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List a(Object[] var0) {
        var2_1 = (Long)var0[0];
        var1_2 = (String)var0[1];
        var4_3 = (var2_1 = XstsTokenNetworkHelper.c ^ var2_1) ^ 39694125167649L;
        var7_4 = new ArrayList<Pair>();
        var8_5 = var1_2.toCharArray();
        var9_6 = 0;
        var6_7 = ZkmStringPool.a("r", (long)-3845404268845459947L, (long)var2_1);
        while (true) {
            block41: {
                if (var9_6 >= var8_5.length) {
                    return var7_4;
                }
                var10_8 = new StringBuilder();
                var11_9 = new StringBuilder();
                while (var9_6 < var8_5.length) {
                    
                    
                    v0 = var8_5[var9_6];
                    v1 = '&';
                
                
                    {
                        if (v0 == v1) break;
                        if (var8_5[var9_6] == ';' || var8_5[var9_6] == '=') break;
                    }
                    var10_8.append(var8_5[var9_6]);
                    ++var9_6;
                }
                
                v8 = var9_6;
                v9 = var8_5.length;
            
                if (v8 >= v9) break block41;
                var12_10 = var8_5[var9_6];
                
                ++var9_6;
                v11 = var12_10;
            
                {
                    if (v11 != '=') break block41;
                }
                while (var9_6 < var8_5.length) {
                    block42: {
                        
                        
                        if (var8_5[var9_6] != '&') {
                        }
                        ** GOTO lbl76
                    
                        v15 = var8_5[var9_6];
                        v16 = ';';
                    
                        
                        if (v15 != v16) break block42;
lbl76:
                        // 2 sources

                        ++var9_6;
                        break;
                    
                    }
                    var11_9.append(var8_5[var9_6]);
                    ++var9_6;
                }
            }
            
            
            if (var10_8.isEmpty()) continue;
        
            v21 = new Object[2];
            v21[1] = var10_8.toString();
            v21[0] = var4_3;
            v22 = new Object[2];
            v22[1] = var11_9.toString();
            v22[0] = var4_3;
            var7_4.add(Pair.of((Object)XstsTokenNetworkHelper.c(v21), (Object)XstsTokenNetworkHelper.c(v22)));
        
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String c(Object[] var0) {
        block33: {
            var2_1 = (Long)var0[0];
            var1_2 = (String)var0[1];
            var2_1 = XstsTokenNetworkHelper.c ^ var2_1;
            var4_3 = ZkmStringPool.a("r", (long)-5852923843953200527L, (long)var2_1);
            
            v0 = var1_2;
        
            {
                if (v0 != null) break block33;
                return null;
            }
        }
        var5_4 = ByteBuffer.allocate(var1_2.length());
        var6_5 = CharBuffer.wrap(var1_2);
        while (true) {
            block35: {
                block34: {
                    if (!var6_5.hasRemaining()) {
                        var5_4.flip();
                        return StandardCharsets.UTF_8.decode(var5_4).toString();
                    }
                    var7_6 = var6_5.get();
                    
                    
                    v3 = var7_6;
                    v4 = '%';
                
                
                    {
                        if (v3 != v4) ** GOTO lbl74
                        if (var6_5.remaining() < 2) ** GOTO lbl74
                    }
                    var8_7 = var6_5.get();
                    var9_8 = var6_5.get();
                    var10_9 = Character.digit(var8_7, 16);
                    var11_10 = Character.digit(var9_8, 16);
                    
                    
                    if (var10_9 == -1) break block34;
                
                
                    {
                        if (var11_10 == -1) break block34;
                    }
                    var5_4.put((byte)((var10_9 << 4) + var11_10));
                    break block35;
                }
                var5_4.put((byte)37);
                var5_4.put((byte)var8_7);
                var5_4.put((byte)var9_8);
            }
            
            continue;
lbl74:
            // 2 sources

            v13 = var7_6;
            v14 = '+';
        
            
            if (v13 == v14) {
                var5_4.put((byte)32);
                continue;
            }
        
            var5_4.put((byte)var7_6);
        }
    }

    static {
        c = 134058215051333L;
        f = new HashMap(13);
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

