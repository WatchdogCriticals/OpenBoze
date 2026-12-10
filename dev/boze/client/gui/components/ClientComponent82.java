/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.authlib.minecraft.UserApiService
 *  com.mojang.authlib.yggdrasil.ProfileResult
 *  com.mojang.authlib.yggdrasil.ServicesKeySet
 *  com.mojang.authlib.yggdrasil.ServicesKeyType
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  net.minecraft.client.User
 *  net.minecraft.client.gui.screens.social.PlayerSocialManager
 *  net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler
 *  net.minecraft.client.multiplayer.ProfileKeyPairManager
 *  net.minecraft.client.multiplayer.chat.report.ReportEnvironment
 *  net.minecraft.client.multiplayer.chat.report.ReportingContext
 *  net.minecraft.client.renderer.texture.SkinTextureDownloader
 *  net.minecraft.client.resources.SkinManager
 *  net.minecraft.client.resources.SkinManager$TextureCache
 *  net.minecraft.server.Services
 *  net.minecraft.util.SignatureValidator
 *  net.minecraft.util.Util
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.authlib.yggdrasil.ServicesKeySet;
import com.mojang.authlib.yggdrasil.ServicesKeyType;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.MicrosoftAlteningMode;
import dev.boze.client.gui.components.ClientComponent83;
import dev.boze.client.mixin.FileCacheAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.mixin.PlayerSkinProviderAccessor;
import dev.boze.client.utils.access.ClientAccessor7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import net.minecraft.client.User;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.multiplayer.chat.report.ReportEnvironment;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.server.Services;
import net.minecraft.util.SignatureValidator;
import net.minecraft.util.Util;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientComponent82
implements ClientAccessor7,
MinecraftAccessor {
    public MicrosoftAlteningMode a;
    public String b;
    public final ClientComponent83 c;
    private static final long h = 128277518808306L;
    private static final Map m;

    public ClientComponent82(MicrosoftAlteningMode microsoftAlteningMode, String string) {
        this.a = microsoftAlteningMode;
        this.b = string;
        this.c = new ClientComponent83();
    }

    public abstract boolean a(Object[] var1);

    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x37644BDD3758L;
        YggdrasilAuthenticationService yggdrasilAuthenticationService = new YggdrasilAuthenticationService(ClientComponent82.l.getProxy());
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = yggdrasilAuthenticationService;
        ClientComponent82.b(objectArray2);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String a() {
        String string;
        block5: {
            long l = h ^ 0x7C9C45853813L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3865050974288500088L, (long)l);
            
            string = this.c.a;
            if (callSite != false) return string;
        
            if (!string.isEmpty()) break block5;
            return this.b;
        }
        string = this.c.a;
        return string;
    }

    public MicrosoftAlteningMode a(Object[] objectArray) {
        return this.a;
    }

    public ClientComponent83 a(Object[] objectArray) {
        return this.c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block13: {
            block12: {
                block11: {
                    var3_1 = (User)var0[0];
                    var1_2 = (Long)var0[1];
                    var1_2 = ClientComponent82.h ^ var1_2;
                    var5_3 = (MinecraftClientAccessor)ClientComponent82.l;
                    var5_3.setSession(var3_1);
                    var6_4 = new YggdrasilAuthenticationService(ClientComponent82.l.getProxy());
                    v0 = ZkmStringPool.a("r", (long)672673898240960897L, (long)var1_2);
                    var7_5 = var6_4.createUserApiService(var3_1.getAccessToken());
                    var5_3.setUserApiService(var7_5);
                    var8_6 = var6_4.createFriendsService(var3_1.getAccessToken());
                    var9_7 = var5_3.getRemoteFriendListUpdateHandler();
                    var10_8 = new RemoteFriendListUpdateHandler(var8_6, ClientComponent82.l);
                    var5_3.setRemoteFriendListUpdateHandler(var10_8);
                    var11_9 = new PlayerSocialManager(ClientComponent82.l, var7_5, var8_6, var10_8);
                    var4_10 = v0;
                    
                    var5_3.setSocialInteractionsManager(var11_9);
                    if (var11_9.isFriendListEnabled()) {
                        var10_8.start();
                    }
                
                    
                    v2 = var9_7;
                    if (var4_10 != false) break block11;
                    if (v2 == null) break block12;
                
                    v2 = var9_7;
                }
                v2.close();
            }
            
            var5_3.setProfileKeys(ProfileKeyPairManager.create((UserApiService)var7_5, (User)var3_1, (Path)ClientComponent82.l.gameDirectory.toPath()));
            var5_3.setAbuseReportContext(ReportingContext.create((ReportEnvironment)ReportEnvironment.local(), (UserApiService)var7_5));
            var5_3.setGameProfileFuture(CompletableFuture.supplyAsync((Supplier<ProfileResult>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$setSession$0(), ()Lcom/mojang/authlib/yggdrasil/ProfileResult;)(), (Executor)Util.ioPool()));
            v4 = var4_10;
            if (var1_2 >= 0L) {
                if (v4 == false) break block13;
            }
            ** GOTO lbl50
        
            {
                v4 = ZkmStringPool.a("r", (long)780432313544800352L, (long)var1_2);
lbl50:
                // 2 sources

                ZkmStringPool.a("r", (boolean)(v4 == false), (long)807478319464909237L, (long)var1_2);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void b(Object[] objectArray) {
        YggdrasilAuthenticationService yggdrasilAuthenticationService = (YggdrasilAuthenticationService)objectArray[0];
        long l = (Long)objectArray[1];
        l = h ^ l;
        MinecraftClientAccessor minecraftClientAccessor = (MinecraftClientAccessor)ClientComponent82.l;
        CallSite callSite = ZkmStringPool.a("r", (long)-1923714614745332327L, (long)l);
        SignatureValidator.from((ServicesKeySet)yggdrasilAuthenticationService.getServicesKeySet(), (ServicesKeyType)ServicesKeyType.PROFILE_KEY);
        SkinManager.TextureCache textureCache = ((PlayerSkinProviderAccessor)ClientComponent82.l.getSkinManager()).getSkinCache();
        Path path = ((FileCacheAccessor)textureCache).getDirectory();
        minecraftClientAccessor.setApiServices(Services.create((YggdrasilAuthenticationService)yggdrasilAuthenticationService, (File)ClientComponent82.l.gameDirectory));
        minecraftClientAccessor.setSkinProvider(new SkinManager(path, ClientComponent82.l.services(), new SkinTextureDownloader(ClientComponent82.l.getProxy(), ClientComponent82.l.getTextureManager(), (Executor)ClientComponent82.l), (Executor)ClientComponent82.l));
        CallSite callSite2 = callSite;
        
        if (ZkmStringPool.a("r", (long)-1732964047837184901L, (long)l) != false) {
            void var4_7;
            ZkmStringPool.a("r", (int)(++var4_7), (long)-1872342589721223790L, (long)l);
        }
    
    }

    @Override
    public JsonObject a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0L;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", this.a.name());
        jsonObject.addProperty("name", this.b);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        jsonObject.add("data", (JsonElement)this.c.a(objectArray2));
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent82 a(Object[] objectArray) {
        long l;
        JsonObject jsonObject;
        block8: {
            jsonObject = (JsonObject)objectArray[0];
            long l2 = (Long)objectArray[1];
            l = (l2 = h ^ l2) ^ 0x153AEA269B8L;
            CallSite callSite = ZkmStringPool.a("r", (long)2200962335959859772L, (long)l2);
            
            if (callSite == false) return this;
        
            {
                if (jsonObject.has("name") && jsonObject.has("data")) break block8;
            }
            this.b = "INVALID";
            return this;
        }
        this.b = jsonObject.get("name").getAsString();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = jsonObject.getAsJsonObject("data");
        objectArray2[0] = l;
        this.c.a(objectArray2);
        return this;
    }

    private static /* synthetic */ ProfileResult lambda$setSession$0() {
        return l.services().sessionService().fetchProfile(l.getUser().getProfileId(), true);
    }

    static {
        long l = h ^ 0x1093DD046235L;
        m = new HashMap(13);
        ZkmStringPool.a("r", (int)0, (long)-7839793850083923803L, (long)l);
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

