/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.player.LocalPlayer
 */
package dev.boze.client.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.IRCCryptoHelper;
import dev.boze.client.utils.data.ClientData43;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class IrcUsernameCryptoHelper {
    public static final IrcUsernameCryptoHelper a;
    private final Map b = new ConcurrentHashMap();
    private final Set c = ConcurrentHashMap.newKeySet();
    private final Set d = ConcurrentHashMap.newKeySet();
    private volatile long e = 0L;
    private static final long f;
    private static final Map i;
    private static final long m;

    private IrcUsernameCryptoHelper() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        ClientPacketListener clientPacketListener;
        long l;
        long l2;
        block23: {
            l2 = (Long)objectArray[0];
            l = (l2 = f ^ l2) ^ 0x6B924A214B53L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2241267187230459418L, (long)l2);
            
            if (!IRCCryptoHelper.a.b(new Object[0])) {
                return;
            }
        
            clientPacketListener = Minecraft.getInstance().getConnection();
            
            
            if (clientPacketListener != null) break block23;
        
            this.b.clear();
            this.c.clear();
            this.d.clear();
            return;
        
        }
        ConcurrentHashMap.KeySetView keySetView = ConcurrentHashMap.newKeySet();
        for (Object object : clientPacketListener.getOnlinePlayers()) {
            GameProfile gameProfile;
            
            gameProfile = object.getProfile();
        
            {
                if (gameProfile == null) continue;
            }
            keySetView.add(object.getProfile().id().toString());
        }
        this.b.keySet().retainAll(keySetView);
        this.c.retainAll(keySetView);
        this.d.retainAll(keySetView);
        Iterator iterator = keySetView.iterator();
        while (true) {
            IrcUsernameCryptoHelper ircUsernameCryptoHelper;
            Object object;
            if (!iterator.hasNext()) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                this.b(objectArray2);
                return;
            }
            object = (String)iterator.next();
            
            ircUsernameCryptoHelper = this;
        
            {
                if (ircUsernameCryptoHelper.c.contains(object)) continue;
            }
            this.d.add(object);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = (l = f ^ l) ^ 0x42E9FBCAB628L;
        CallSite callSite = ZkmStringPool.a("r", (long)-9187490074028746372L, (long)l);
        
        bl = this.d.isEmpty();
    
        {
            if (bl) return;
        }
        long l3 = System.currentTimeMillis() - this.e - m;
        if ((l3 == 0L ? 0 : (l3 < 0L ? -1 : 1)) < 0) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>(200);
        for (String string : this.d) {
            int n;
            
            arrayList.add(string);
            n = arrayList.size();
        
            {
                if (n < 200) continue;
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = arrayList;
        objectArray2[0] = l2;
        
        if (!IRCCryptoHelper.a.a(objectArray2)) {
            return;
        }
    
        this.e = System.currentTimeMillis();
        this.d.removeAll(arrayList);
        this.c.addAll(arrayList);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        JsonObject jsonObject;
        block12: {
            String string;
            JsonObject jsonObject2;
            jsonObject = (JsonObject)objectArray[0];
            l4 = (Long)objectArray[1];
            long l5 = l4 = f ^ l4;
            l3 = l5 ^ 0x2EE9815A1E9EL;
            l2 = l5 ^ 0x3AA39BB168A4L;
            l = l5 ^ 0x167CDBD08401L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4739947674802657477L, (long)l4);
            
            jsonObject2 = jsonObject;
            string = "entries";
        
            if (jsonObject2.has(string)) break block12;
            return;
        }
        for (JsonElement jsonElement : jsonObject.getAsJsonArray("entries")) {
            String string;
            JsonObject jsonObject3 = jsonElement.getAsJsonObject();
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = "uuid";
            objectArray2[1] = jsonObject3;
            objectArray2[0] = l2;
            String string2 = IrcUsernameCryptoHelper.d(objectArray2);
            
            string = string2;
        
            if (string == null) {
                continue;
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = "ircUsername";
            objectArray3[1] = jsonObject3;
            objectArray3[0] = l2;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l;
            objectArray4[0] = jsonObject3;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = "anonymous";
            objectArray5[1] = jsonObject3;
            objectArray5[0] = l3;
            this.b.put(string2, new ClientData43(IrcUsernameCryptoHelper.d(objectArray3), IrcUsernameCryptoHelper.c(objectArray4), IrcUsernameCryptoHelper.c(objectArray5)));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] var1_1) {
        block23: {
            block25: {
                block22: {
                    block24: {
                        block21: {
                            block20: {
                                var2_2 = (JsonObject)var1_1[0];
                                var3_3 = (Long)var1_1[1];
                                v0 = var3_3 = IrcUsernameCryptoHelper.f ^ var3_3;
                                var5_4 = v0 ^ 139827030296337L;
                                var7_5 = v0 ^ 118086343848235L;
                                var9_6 = v0 ^ 78861487447438L;
                                v1 = new Object[3];
                                v1[2] = "uuid";
                                v1[1] = var2_2;
                                v1[0] = var7_5;
                                var12_7 = IrcUsernameCryptoHelper.d(v1);
                                var11_8 = ZkmStringPool.a("r", (long)2861759895576805044L, (long)var3_3);
                                
                                if (var12_7 == null) return;
                            
                                {
                                    if (this.c.contains(var12_7)) break block20;
                                }
                                return;
                            }
                            
                            
                            if (!var2_2.has("online")) break block21;
                        
                            v5 = var2_2.get("online").getAsBoolean();
                        
                            
                            if (!v5) break block21;
                        
                            v8 = true;
                            break block24;
                        }
                        v8 = var13_9 = false;
                    }
                    if (!var13_9) ** GOTO lbl86
                    var14_10 = (ClientData43)this.b.get(var12_7);
                    
                    if (var14_10 == null) break block22;
                
                    v10 = var14_10.bL();
                    break block25;
                }
                v10 = null;
            }
            var15_11 = v10;
            
            v11 = var15_11;
        
            {
                if (v11 != null) break block23;
            }
            this.c.remove(var12_7);
            return;
        }
        v14 = new Object[2];
        v14[1] = var9_6;
        v14[0] = var2_2;
        v15 = new Object[3];
        v15[2] = "anonymous";
        v15[1] = var2_2;
        v15[0] = var5_4;
        this.b.put(var12_7, new ClientData43(var15_11, IrcUsernameCryptoHelper.c(v14), IrcUsernameCryptoHelper.c(v15)));
        
        return;
lbl86:
        // 1 sources

        this.b.remove(var12_7);
        return;
    
    }

    public String a(Object[] objectArray) {
        String string;
        block4: {
            block3: {
                ClientData43 clientData43;
                block2: {
                    long l = (Long)objectArray[0];
                    String string2 = (String)objectArray[1];
                    l = f ^ l;
                    ClientData43 clientData432 = (ClientData43)this.b.get(string2);
                    CallSite callSite = ZkmStringPool.a("r", (long)-6343490237671407884L, (long)l);
                    
                    clientData43 = clientData432;
                    if (callSite == null) break block2;
                    if (clientData43 == null) break block3;
                
                    clientData43 = clientData432;
                }
                string = clientData43.bM();
                break block4;
            }
            string = null;
        }
        return string;
    }

    public boolean a(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.b.containsKey(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Collection a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = f ^ l) ^ 0x1AE85DAA9BB4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        String string = IrcUsernameCryptoHelper.b(objectArray2);
        ArrayList<String> arrayList = new ArrayList<String>();
        CallSite callSite = ZkmStringPool.a("r", (long)-865170069729924355L, (long)l);
        Iterator iterator = this.b.entrySet().iterator();
        while (iterator.hasNext()) {
            boolean bl;
            ClientData43 clientData43;
            Map.Entry entry = iterator.next();
            ClientData43 clientData432 = (ClientData43)entry.getValue();
            
            clientData43 = clientData432;
        
            {
                if (clientData43.bL() == null) continue;
            }
            
            bl = clientData432.bN();
        
            {
                if (bl) continue;
            }
            
            
            if (((String)entry.getKey()).equals(string)) continue;
        
            arrayList.add(clientData432.bL());
        
        }
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(Object[] objectArray) {
        LocalPlayer localPlayer;
        block5: {
            long l = (Long)objectArray[0];
            l = f ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)4864780639079766656L, (long)l);
            
            localPlayer = Minecraft.getInstance().player;
            if (callSite == null) break block5;
        
            {
                if (localPlayer == null) return null;
            }
            localPlayer = Minecraft.getInstance().player;
        }
        String string = localPlayer.getStringUUID();
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = f ^ l;
        Iterator iterator = this.b.values().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-8665636319765406018L, (long)l);
        while (iterator.hasNext()) {
            String string2;
            ClientData43 clientData43 = (ClientData43)iterator.next();
            
            string2 = clientData43.bL();
        
            {
                if (string2 == null) continue;
            }
            if (clientData43.bL().equalsIgnoreCase(string)) return true;
        }
        return false;
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)-8720010790169190893L, (long)l);
        }
    }

    public void e(Object[] objectArray) {
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e = 0L;
    }

    private static String c(Object[] objectArray) {
        String string;
        block2: {
            block3: {
                JsonObject jsonObject = (JsonObject)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = (l = f ^ l) ^ 0x5667B835C76CL;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = "cape";
                objectArray2[1] = jsonObject;
                objectArray2[0] = l2;
                String string2 = IrcUsernameCryptoHelper.d(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)1292601777618045171L, (long)l);
                
                string = string2;
                if (callSite == null) break block2;
                if (string == null) break block3;
            
                string = string2;
                break block2;
            }
            string = "none";
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block13: {
            String string;
            JsonObject jsonObject;
            block12: {
                l = (Long)objectArray[0];
                jsonObject = (JsonObject)objectArray[1];
                string = (String)objectArray[2];
                l = f ^ l;
                callSite = ZkmStringPool.a("r", (long)-8399487210067537300L, (long)l);
                
                bl = jsonObject.has(string);
                if (callSite == null) break block12;
            
                {
                    if (!bl) return false;
                }
                bl = jsonObject.get(string).isJsonPrimitive();
            }
            
            if (callSite == null) break block13;
        
            {
                if (!bl) return false;
            }
            bl = jsonObject.get(string).getAsBoolean();
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String d(Object[] objectArray) {
        JsonElement jsonElement;
        boolean bl;
        String string;
        JsonObject jsonObject;
        long l;
        block10: {
            l = (Long)objectArray[0];
            jsonObject = (JsonObject)objectArray[1];
            string = (String)objectArray[2];
            l = f ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-192226893668834218L, (long)l);
            
            bl = jsonObject.has(string);
            if (callSite == null) break block10;
        
            {
                if (!bl) return null;
                bl = jsonObject.get(string).isJsonPrimitive();
            }
        }
        
        if (!bl) return null;
        jsonElement = jsonObject.get(string);
    
        String string2 = jsonElement.getAsString();
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        f = 134934858836937L;
        i = new HashMap(13);
        long l = f ^ 0x3E4D5DAC17FBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4546756380605766739L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new IrcUsernameCryptoHelper();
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

