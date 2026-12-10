/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.Environment
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  net.minecraft.client.User
 */
package dev.boze.client.utils;

import com.mojang.authlib.Environment;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import de.florianmichael.waybackauthlib.WaybackAuthLib;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.MicrosoftAlteningMode;
import dev.boze.client.gui.components.ClientComponent82;
import dev.boze.client.instances.impl.ChatImpl;
import java.util.Optional;
import net.minecraft.client.User;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TheAlteningHelper
extends ClientComponent82 {
    private static final Environment e = new Environment("http://sessionserver.thealtening.com", "http://authserver.thealtening.com", "https://api.mojang.com", "The Altening");
    private static final YggdrasilAuthenticationService f = new YggdrasilAuthenticationService(l.getProxy(), e);
    private WaybackAuthLib g = null;

    public TheAlteningHelper(String string) {
        super(MicrosoftAlteningMode.Altening, string);
    }

    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x4A5905A0DF87L;
        long l4 = l2 ^ 0x5DFF1799FC7FL;
        long l5 = l2 ^ 0x2116FFA1D228L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        this.g = this.a(objectArray2);
        try {
            this.g.logIn();
            this.c.a = this.g.getCurrentProfile().name();
            this.c.b = this.g.getCurrentProfile().id().toString();
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            this.c.a(objectArray3);
            return true;
        }
        catch (Exception exception) {
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = new Object[]{exception};
            objectArray4[1] = l4;
            objectArray4[0] = "Error while logging in with TheAltening";
            ChatImpl.h(objectArray4);
            return false;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean b(Object[] var1_1) {
        block6: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2;
            var4_3 = v0 ^ 68063897466781L;
            var6_4 = v0 ^ 125331229498176L;
            var8_5 = v0 ^ 60903909046104L;
            var10_6 = ZkmStringPool.a("r", (long)2818480163080567722L, (long)var2_2);
            v1 = this.g;
            if (var10_6 == false) ** GOTO lbl28
            {
                catch (Exception v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)2743170844511903787L, (long)var2_2);
                }
            }
            try {
                if (v1 != null) break block6;
                return false;
            }
            catch (Exception v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)2743170844511903787L, (long)var2_2);
            }
        }
        v4 = new Object[2];
        v4[1] = var8_5;
        v4[0] = TheAlteningHelper.f;
        TheAlteningHelper.b(v4);
        try {
            v1 = this.g;
lbl28:
            // 2 sources

            v1.logIn();
            v5 = new Object[2];
            v5[1] = var6_4;
            v5[0] = new User(this.g.getCurrentProfile().name(), this.g.getCurrentProfile().id(), this.g.getAccessToken(), Optional.empty(), Optional.empty());
            TheAlteningHelper.a(v5);
            return true;
        }
        catch (Exception var11_7) {
            v6 = new Object[3];
            v6[2] = new Object[]{var11_7};
            v6[1] = var4_3;
            v6[0] = "Error while logging in with TheAltening";
            ChatImpl.h(v6);
            return false;
        }
    }

    private WaybackAuthLib a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        WaybackAuthLib waybackAuthLib = new WaybackAuthLib(e.servicesHost());
        waybackAuthLib.setUsername(this.b);
        waybackAuthLib.setPassword("password");
        return waybackAuthLib;
    }

    private static String b(byte[] byArray) {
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

