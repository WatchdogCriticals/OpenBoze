/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.mojang.authlib.GameProfile
 *  com.mojang.blaze3d.platform.NativeImage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  net.minecraft.resources.Identifier
 */
package dev.boze.client.utils;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.platform.NativeImage;
import dev.boze.api.utility.cape.CapeLoadResult;
import dev.boze.api.utility.cape.CapeSource;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.IrcUsernameCryptoHelper;
import dev.boze.client.utils.MutesTaskHelper;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class UserAgentFileHelper {
    private static final Pattern a;
    private static final Map b;
    private static final Set c;
    private static final Set d;
    public static final Map e;
    public static final List f;
    private static final Map g;
    private static final Map h;
    private static final Set i;
    private static final Queue j;
    private static final Queue k;
    private static ScheduledExecutorService l;
    private static final long n;
    private static final Map q;

    public static void a(Object[] objectArray) {
        ScheduledExecutorService scheduledExecutorService;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = n ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7288959929658784805L, (long)l);
                
                scheduledExecutorService = UserAgentFileHelper.l;
                if (callSite == null) break block2;
                if (scheduledExecutorService == null) break block3;
            
                return;
            }
            l = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("<UNRESOLVED_ZKM_STRING:dev/boze/client/tF.a>").build());
            l.scheduleAtFixedRate(UserAgentFileHelper::g, 0L, 0L, TimeUnit.SECONDS);
            scheduledExecutorService = l;
        }
        scheduledExecutorService.scheduleAtFixedRate(UserAgentFileHelper::f, 0L, 0L, TimeUnit.SECONDS);
    }

    public static void b(Object[] objectArray) {
        block4: {
            Runnable runnable;
            long l = (Long)objectArray[0];
            long l2 = (l = n ^ l) ^ 0x18A20B06D7E3L;
            CallSite callSite = ZkmStringPool.a("r", (long)646579183982694906L, (long)l);
            while ((runnable = (Runnable)k.poll()) != null) {
                
                runnable.run();
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            UserAgentFileHelper.e(objectArray2);
        }
    }

    public static boolean a() {
        long l = n ^ 0x1B277EE5AB56L;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)IRC.x, (Object)new Object[0], (long)8743968237952585925L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        String string;
        block8: {
            String string2;
            CallSite callSite;
            String string3;
            long l;
            block7: {
                string = (String)objectArray[0];
                l = (Long)objectArray[1];
                long l2 = (l = n ^ l) ^ 0x3545AE0A581L;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = string;
                objectArray2[0] = l2;
                string3 = IrcUsernameCryptoHelper.a.a(objectArray2);
                callSite = ZkmStringPool.a("r", (long)3008154757158891708L, (long)l);
                
                string2 = string3;
                if (callSite == null) break block7;
                if (string2 == null) break block8;
            
                string2 = "none";
            }
            
            bl = string2.equals(string3);
            if (callSite == null) return bl;
        
            if (bl) break block8;
            return true;
        }
        bl = g.containsKey(string);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Identifier a(Object[] objectArray) {
        String string;
        String string2;
        block36: {
            String string3;
            String string4;
            CallSite callSite;
            long l;
            long l2;
            block33: {
                block34: {
                    boolean bl;
                    long l3;
                    long l4;
                    long l5;
                    block30: {
                        block31: {
                            l2 = (Long)objectArray[0];
                            string2 = (String)objectArray[1];
                            long l6 = l2 = n ^ l2;
                            long l7 = l6 ^ 0x7AD05D2FA62EL;
                            l5 = l6 ^ 0x587DE59E1B4FL;
                            l4 = l6 ^ 0x54F800D1B749L;
                            l3 = l6 ^ 0x7AC1D3DF1757L;
                            l = l6 ^ 0x17A0C9498987L;
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = string2;
                            objectArray2[0] = l7;
                            String string5 = IrcUsernameCryptoHelper.a.a(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)3031033962116182803L, (long)l2);
                            
                            string4 = string5;
                            if (callSite == null) break block30;
                        
                            {
                                if (string4 == null) break block31;
                                if ("none".equals(string5)) break block31;
                            }
                            Identifier identifier = (Identifier)b.get(string5);
                            
                            
                            if (identifier != null) {
                                return identifier;
                            }
                        
                        
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l4;
                            objectArray3[0] = string5;
                            UserAgentFileHelper.c(objectArray3);
                            return null;
                        }
                        string4 = string2;
                    }
                    
                    if (callSite == null) break block33;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = string4;
                    objectArray4[0] = l5;
                    bl = UserAgentFileHelper.b(objectArray4);
                
                    if (bl) {
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l3;
                        string3 = UserAgentFileHelper.a(objectArray5);
                        
                        if (string3 == null) break block34;
                    
                        Identifier identifier = (Identifier)b.get(string3);
                        
                        
                        if (identifier != null) {
                            return identifier;
                        }
                    
                    
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = l4;
                        objectArray6[0] = string3;
                        UserAgentFileHelper.c(objectArray6);
                        return null;
                    }
                }
                string4 = (String)g.get(string2);
            }
            string = string3 = string4;
            
            if (callSite == null) return (Identifier)string;
            if (string == null) break block36;
        
            Identifier identifier = (Identifier)h.get(string3);
            
            
            if (identifier != null) {
                return identifier;
            }
        
        
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = string3;
            objectArray7[0] = l;
            UserAgentFileHelper.f(objectArray7);
            return null;
        }
        string = e.get(string2);
        return (Identifier)string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean b(Object[] objectArray) {
        LocalPlayer localPlayer;
        CallSite callSite;
        String string;
        long l;
        block7: {
            l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = n ^ l;
            callSite = ZkmStringPool.a("r", (long)-1887549326306722611L, (long)l);
            
            localPlayer = Minecraft.getInstance().player;
            if (callSite == null) break block7;
        
            {
                if (localPlayer == null) return false;
            }
            localPlayer = Minecraft.getInstance().player;
        }
        
        boolean bl = localPlayer.getStringUUID().equals(string);
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String a(Object[] objectArray) {
        boolean bl;
        long l;
        block13: {
            List list;
            block14: {
                String string;
                CallSite callSite;
                String string2;
                block12: {
                    l = (Long)objectArray[0];
                    l = n ^ l;
                    string2 = MutesTaskHelper.a.a(new Object[0]);
                    callSite = ZkmStringPool.a("r", (long)-1597034732234428203L, (long)l);
                    
                    string = string2;
                    if (callSite == null) break block12;
                    if (string == null) return null;
                
                    string = "none";
                }
                
                if (string.equals(string2)) {
                    return null;
                }
            
                list = MutesTaskHelper.a.b(new Object[0]);
                
                bl = list.contains(string2);
                if (callSite == null) break block13;
            
                if (!bl) break block14;
                return string2;
            }
            bl = list.contains("standard");
        }
        
        if (!bl) return null;
        return "standard";
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        boolean bl;
        String string;
        PlayerInfo playerInfo;
        ClientPacketListener clientPacketListener;
        long l;
        String string2;
        block28: {
            ClientPacketListener clientPacketListener2;
            string2 = (String)objectArray[0];
            l = (Long)objectArray[1];
            l = n ^ l;
            clientPacketListener = Minecraft.getInstance().getConnection();
            CallSite callSite = ZkmStringPool.a("r", (long)-8672121313308123483L, (long)l);
            
            clientPacketListener2 = clientPacketListener;
        
            {
                if (clientPacketListener2 != null) break block28;
                return false;
            }
        }
        Iterator iterator = clientPacketListener.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            String string3;
            GameProfile gameProfile;
            playerInfo = (PlayerInfo)iterator.next();
            
            gameProfile = playerInfo.getProfile();
        
            {
                if (gameProfile == null) continue;
            }
            
            string3 = playerInfo.getProfile().name();
        
            {
                if (string3 == null) continue;
            }
            if (!playerInfo.getProfile().name().equalsIgnoreCase(string2)) {
                continue;
            }
            break block29;
        }
        return false;
        {
            block29: {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
                }
            }
            string = playerInfo.getProfile().id().toString();
        }
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
        }
        String string4 = string;
        
        bl = g.containsKey(string4);
    
        {
            if (!bl) return false;
        }
        
        if (IrcUsernameCryptoHelper.a.a(new Object[]{string4})) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void c(Object[] objectArray) {
        boolean bl;
        String string;
        block19: {
            CallSite callSite;
            long l;
            block18: {
                block17: {
                    string = (String)objectArray[0];
                    l = (Long)objectArray[1];
                    l = n ^ l;
                    callSite = ZkmStringPool.a("r", (long)5316533885343502539L, (long)l);
                    
                    if (string == null) return;
                
                    {
                        bl = b.containsKey(string);
                        if (callSite == null) break block17;
                        if (bl) return;
                    }
                    bl = c.contains(string);
                }
                
                if (callSite == null) break block18;
            
                {
                    if (bl) return;
                }
                bl = a.matcher(string).matches();
            }
            
            if (callSite == null) break block19;
            if (!bl) {
                return;
            }
        
            bl = d.add(string);
        }
        if (!bl) {
            return;
        }
        String string2 = string;
        BozeTaskHelper.b(new Object[]{() -> {
            long l = n ^ 0x7DFC5C8A49BFL;
            long l2 = l ^ 0x7AA909DAA3D6L;
            try {
                File file = new File(GETFileHelper.f, string2 + ".png");
                try {
                    if (!file.exists()) {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = file;
                        objectArray[1] = "https://boze.dev/assets/capes/" + string2 + ".png";
                        objectArray[0] = l2;
                        UserAgentFileHelper.d(objectArray);
                    }
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-7216419287864924987L, (long)l);
                }
                NativeImage nativeImage = NativeImage.read((InputStream)new FileInputStream(file));
                Identifier identifier = Identifier.fromNamespaceAndPath((String)"boze", (String)("capes/" + string2));
                String string2 = string2;
                NativeImage nativeImage2 = nativeImage;
                Identifier identifier2 = identifier;
                k.add(() -> {
                    Minecraft.getInstance().getTextureManager().register(identifier2, (AbstractTexture)new DynamicTexture(null, nativeImage2));
                    b.put(string2, identifier2);
                });
            }
            catch (Exception exception) {
                c.add(string2);
                Bootstrap.a.warn("[Boze] [IRC] Could not load cape '{}': {}", (Object)string2, (Object)exception.toString());
            }
            finally {
                d.remove(string2);
            }
        }});
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void d(Object[] var0) {
        var1_1 = (Long)var0[0];
        var4_2 = (String)var0[1];
        var3_3 = (File)var0[2];
        var1_1 = UserAgentFileHelper.n ^ var1_1;
        var6_4 = (HttpsURLConnection)ZkmStringPool.a("\u00fd", (Object)new URL(var4_2), (Object)Minecraft.getInstance().getProxy(), (long)-1392340428399775570L, (long)var1_1);
        var5_5 = ZkmStringPool.a("r", (long)-1235571117542688807L, (long)var1_1);
        try {
            ZkmStringPool.a("\u00fd", (Object)var6_4, (Object)"User-Agent", (Object)"Mozilla/4.0", (long)-1405333352479297495L, (long)var1_1);
            ZkmStringPool.a("\u00fd", (Object)var6_4, (long)-1352389055054539673L, (long)var1_1);
            if (ZkmStringPool.a("\u00fd", (Object)var6_4, (long)-1280296542972839624L, (long)var1_1) != 200) {
                throw new Exception("HTTP " + (int)ZkmStringPool.a("\u00fd", (Object)var6_4, (long)-1280296542972839624L, (long)var1_1));
            }
        }
        catch (Throwable v0) {
            throw ZkmStringPool.a("r", (Object)v0, (long)-1396832184036371582L, (long)var1_1);
        }
        var7_6 = new BufferedInputStream((InputStream)ZkmStringPool.a("\u00fd", (Object)var6_4, (long)-1347442323921361008L, (long)var1_1));
        var8_7 = new FileOutputStream(var3_3);
        {
            catch (Throwable var8_8) {
                throw var8_8;
            }
        }
        var9_9 = new byte[4096];
        var10_12 = 0L;
        while ((var12_14 = var7_6.read(var9_9)) != -1) {
            var10_12 += (long)var12_14;
        }
        ** GOTO lbl45
        {
            try {
                if (var5_5 == null) return;
            }
            catch (Throwable v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)-1396832184036371582L, (long)var1_1);
            }
            {
                catch (Throwable v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-1396832184036371582L, (long)var1_1);
                }
            }
            try {
                if (var10_12 > 0x100000L) {
                    throw new Exception("Cape too large");
                }
                ** GOTO lbl43
            }
            catch (Throwable v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)-1396832184036371582L, (long)var1_1);
lbl43:
                // 1 sources

                var8_7.write(var9_9, 0, var12_14);
                continue;
lbl45:
                // 1 sources

                ** try [egrp 7[TRYBLOCK] [19 : 292->322)] { 
lbl46:
                // 1 sources

                var8_7.close();
                return;
                catch (Throwable var9_10) {
                    try {
                        var8_7.close();
                        throw var9_10;
                    }
                    catch (Throwable var10_13) {
                        var9_10.addSuppressed(var10_13);
                    }
                    throw var9_10;
                    break;
                }
            }
        }
lbl56:
        // 1 sources

        finally {
            var7_6.close();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] objectArray) {
        ClientPacketListener clientPacketListener;
        long l;
        block23: {
            l = (Long)objectArray[0];
            l = n ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)831805007350878856L, (long)l);
            
            if (!UserAgentFileHelper.a()) {
                return;
            }
        
            clientPacketListener = Minecraft.getInstance().getConnection();
            
            
            if (clientPacketListener != null) break block23;
        
            g.clear();
            i.clear();
            j.clear();
            return;
        
        }
        HashSet<String> hashSet = new HashSet<String>();
        for (PlayerInfo playerInfo : clientPacketListener.getOnlinePlayers()) {
            GameProfile gameProfile;
            
            gameProfile = playerInfo.getProfile();
        
            {
                if (gameProfile == null) continue;
            }
            hashSet.add(playerInfo.getProfile().id().toString());
        }
        g.keySet().retainAll(hashSet);
        i.retainAll(hashSet);
        Iterator iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            String string = (String)iterator.next();
            
            bl = IrcUsernameCryptoHelper.a.a(new Object[]{string});
        
            {
                if (bl) continue;
            }
            
            
            if (!i.add(string)) continue;
        
            j.add(string);
        
        }
    }

    /*
     * Exception decompiling
     */
    private static void f() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[TRYBLOCK]], but top level block is 33[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void f(Object[] objectArray) {
        boolean bl;
        String string;
        String string2;
        block19: {
            CallSite callSite;
            long l;
            block18: {
                block17: {
                    l = (Long)objectArray[0];
                    string2 = (String)objectArray[1];
                    l = n ^ l;
                    string = "legacy/" + string2;
                    callSite = ZkmStringPool.a("r", (long)8576643962832563717L, (long)l);
                    
                    if (string2 == null) return;
                
                    {
                        bl = h.containsKey(string2);
                        if (callSite == null) break block17;
                        if (bl) return;
                    }
                    bl = c.contains(string);
                }
                
                if (callSite == null) break block18;
            
                {
                    if (bl) return;
                }
                bl = a.matcher(string2).matches();
            }
            
            if (callSite == null) break block19;
            if (!bl) {
                return;
            }
        
            bl = d.add(string);
        }
        if (!bl) {
            return;
        }
        String string3 = string;
        String string4 = string2;
        BozeTaskHelper.b(new Object[]{() -> {
            long l = n ^ 0x28198CD24E78L;
            long l2 = l ^ 0x2F4CD982A411L;
            try {
                File file = new File(GETFileHelper.f, "legacy_" + string4 + ".png");
                try {
                    if (!file.exists()) {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = file;
                        objectArray[1] = "https://boze.dev/webfiles/downloads/capes/" + string4 + ".png";
                        objectArray[0] = l2;
                        UserAgentFileHelper.d(objectArray);
                    }
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-7197467980084501758L, (long)l);
                }
                NativeImage nativeImage = NativeImage.read((InputStream)new FileInputStream(file));
                Identifier identifier = Identifier.fromNamespaceAndPath((String)"boze", (String)("capes/legacy/" + string4));
                String string3 = string4;
                NativeImage nativeImage2 = nativeImage;
                Identifier identifier2 = identifier;
                k.add(() -> {
                    Minecraft.getInstance().getTextureManager().register(identifier2, (AbstractTexture)new DynamicTexture(null, nativeImage2));
                    h.put(string3, identifier2);
                });
            }
            catch (Exception exception) {
                c.add(string3);
                Bootstrap.a.warn("[Boze] [IRC] Could not load legacy cape '{}': {}", (Object)string4, (Object)exception.toString());
            }
            finally {
                d.remove(string3);
            }
        }});
    }

    /*
     * Exception decompiling
     */
    private static void g() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void g(Object[] objectArray) {
        String string = (String)objectArray[0];
        e.remove(string);
    }

    private static /* synthetic */ void lambda$fetchAddonCapes$0(Identifier identifier, NativeImage nativeImage, GameProfile gameProfile, CapeSource capeSource) {
        Minecraft.getInstance().getTextureManager().register(identifier, (AbstractTexture)new DynamicTexture(null, nativeImage));
        e.put(gameProfile.id().toString(), identifier);
        capeSource.callback(gameProfile, CapeLoadResult.Success, identifier);
    }

    static {
        n = 51448859579537L;
        long l = n ^ 0x60916B92D250L;
        q = new HashMap(13);
        ZkmStringPool.a("r", (Object)new Module[2], (long)174341484808248835L, (long)l);
        a = Pattern.compile("^[a-z0-9_]{1,32}$");
        b = new ConcurrentHashMap();
        c = ConcurrentHashMap.newKeySet();
        d = ConcurrentHashMap.newKeySet();
        e = new HashMap();
        f = new CopyOnWriteArrayList();
        g = new ConcurrentHashMap();
        h = new ConcurrentHashMap();
        i = ConcurrentHashMap.newKeySet();
        j = new ConcurrentLinkedQueue();
        k = new ConcurrentLinkedQueue();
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

